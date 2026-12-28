package com.snowflake.dlsync.doa;

import com.snowflake.dlsync.models.Script;
import com.snowflake.dlsync.models.TestScript;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScriptSourceTest {

    @TempDir
    Path tempDir;

    @ParameterizedTest
    @CsvSource({
            "scripts, SAMPLE_VIEW.SQL, SAMPLE_VIEW_TEST.SQL",
            "scripts, sample_view.sql, sample_view_test.sql",
            "scripts, SAMPLE_VIEW.sql, SAMPLE_VIEW_TEST.sql",
            "scripts (v1), SAMPLE_VIEW.SQL, SAMPLE_VIEW_TEST.SQL"
    })
    void getTestScriptsFindsMatchingTestFile(String root, String scriptName, String testName) throws IOException {
        Path scriptRoot = tempDir.resolve(root);
        write(scriptRoot.resolve("main/DB1/SCHEMA1/VIEWS").resolve(scriptName), "create or replace view DB1.SCHEMA1.SAMPLE_VIEW as select 1 as id;");
        write(scriptRoot.resolve("main/DB1/SCHEMA1/VIEWS/UNTESTED.SQL"), "create or replace view DB1.SCHEMA1.UNTESTED as select 1 as id;");
        write(scriptRoot.resolve("test/DB1/SCHEMA1/VIEWS").resolve(testName), "with expected_data as (select 1 as id) select * from SAMPLE_VIEW;");
        ScriptSource scriptSource = new ScriptSource(scriptRoot.toString());

        List<Script> scripts = scriptSource.getAllScripts();
        List<TestScript> testScripts = scriptSource.getTestScripts(scripts);

        assertEquals(2, scripts.size());
        assertEquals(1, testScripts.size());
        assertEquals("SAMPLE_VIEW_TEST", testScripts.get(0).getObjectName());
    }

    private static void write(Path path, String content) throws IOException {
        Files.createDirectories(path.getParent());
        Files.writeString(path, content);
    }
}
