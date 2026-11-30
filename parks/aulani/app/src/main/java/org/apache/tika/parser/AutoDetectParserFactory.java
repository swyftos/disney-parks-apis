package org.apache.tika.parser;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.exception.TikaException;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class AutoDetectParserFactory extends ParserFactory {
    public static final String TIKA_CONFIG_PATH = "tika_config_path";

    public AutoDetectParserFactory(Map<String, String> map) {
        super(map);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    @Override // org.apache.tika.parser.ParserFactory
    public Parser build() throws TikaException, SAXException, IOException {
        TikaConfig defaultConfig;
        String strRemove = this.args.remove(TIKA_CONFIG_PATH);
        if (strRemove == null) {
            defaultConfig = null;
        } else if (Files.isReadable(Paths.get(strRemove, new String[0]))) {
            defaultConfig = new TikaConfig(Paths.get(strRemove, new String[0]));
        } else if (getClass().getResource(strRemove) != null) {
            InputStream resourceAsStream = getClass().getResourceAsStream(strRemove);
            try {
                TikaConfig tikaConfig = new TikaConfig(resourceAsStream);
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                defaultConfig = tikaConfig;
            } catch (Throwable th) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } else {
            defaultConfig = null;
        }
        if (defaultConfig == null) {
            defaultConfig = TikaConfig.getDefaultConfig();
        }
        return new AutoDetectParser(defaultConfig);
    }
}
