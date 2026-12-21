package gherkin;

import cucumber.util.Encoding;
import gherkin.ast.Location;
import gherkin.deps.com.google.gson.Gson;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class GherkinDialectProvider implements IGherkinDialectProvider {
    private static Map DIALECTS;
    private final String default_dialect_name;

    static {
        try {
            DIALECTS = (Map) new Gson().fromJson((Reader) new InputStreamReader(GherkinDialectProvider.class.getResourceAsStream("/gherkin/gherkin-languages.json"), Encoding.DEFAULT_ENCODING), Map.class);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public GherkinDialectProvider(String str) {
        this.default_dialect_name = str;
    }

    public GherkinDialectProvider() {
        this("en");
    }

    @Override // gherkin.IGherkinDialectProvider
    public GherkinDialect getDefaultDialect() {
        return getDialect(this.default_dialect_name, null);
    }

    @Override // gherkin.IGherkinDialectProvider
    public GherkinDialect getDialect(String str, Location location) {
        Map map = (Map) DIALECTS.get(str);
        if (map == null) {
            throw new ParserException.NoSuchLanguageException(str, location);
        }
        return new GherkinDialect(str, map);
    }

    @Override // gherkin.IGherkinDialectProvider
    public List<String> getLanguages() {
        ArrayList arrayList = new ArrayList(DIALECTS.keySet());
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }
}
