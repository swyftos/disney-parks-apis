package org.apache.tika.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.ParserDecorator;

/* JADX INFO: loaded from: classes9.dex */
public class ParserUtils {
    public static final Property EMBEDDED_PARSER = Property.internalText("X-TIKA:EXCEPTION:embedded_parser");

    public static Metadata cloneMetadata(Metadata metadata) {
        Metadata metadata2 = new Metadata();
        for (String str : metadata.names()) {
            if (metadata.isMultiValued(str)) {
                for (String str2 : metadata.getValues(str)) {
                    metadata2.add(str, str2);
                }
            } else {
                metadata2.set(str, metadata.get(str));
            }
        }
        return metadata2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream, org.apache.tika.io.TikaInputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static InputStream ensureStreamReReadable(InputStream inputStream, TemporaryResources temporaryResources, Metadata metadata) throws IOException {
        ?? r0;
        if (inputStream instanceof RereadableInputStream) {
            return inputStream;
        }
        TikaInputStream tikaInputStreamCast = TikaInputStream.cast(inputStream);
        if (tikaInputStreamCast == null) {
            r0 = tikaInputStreamCast;
            r0 = TikaInputStream.get(inputStream, temporaryResources, metadata);
        }
        r0 = tikaInputStreamCast;
        if (r0.getInputStreamFactory() != null) {
            return r0;
        }
        r0.getFile();
        r0.mark(-1);
        return r0;
    }

    public static String getParserClassname(Parser parser) {
        return parser instanceof ParserDecorator ? ((ParserDecorator) parser).getWrappedParser().getClass().getName() : parser.getClass().getName();
    }

    public static void recordParserDetails(Parser parser, Metadata metadata) {
        recordParserDetails(getParserClassname(parser), metadata);
    }

    public static void recordParserFailure(Parser parser, Throwable th, Metadata metadata) {
        metadata.add(TikaCoreProperties.EMBEDDED_EXCEPTION, ExceptionUtils.getStackTrace(th));
        metadata.add(EMBEDDED_PARSER, getParserClassname(parser));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream, org.apache.tika.io.TikaInputStream] */
    public static InputStream streamResetForReRead(InputStream inputStream, TemporaryResources temporaryResources) throws IOException {
        if (inputStream instanceof RereadableInputStream) {
            ((RereadableInputStream) inputStream).rewind();
            return inputStream;
        }
        ?? r1 = (TikaInputStream) inputStream;
        if (r1.getInputStreamFactory() != null) {
            return TikaInputStream.get(r1.getInputStreamFactory(), temporaryResources);
        }
        r1.reset();
        r1.mark(-1);
        return r1;
    }

    public static void recordParserDetails(final String str, Metadata metadata) {
        Property property = TikaCoreProperties.TIKA_PARSED_BY;
        String[] values = metadata.getValues(property);
        if (values != null && values.length != 0) {
            Stream stream = Arrays.stream(values);
            Objects.requireNonNull(str);
            if (stream.noneMatch(new Predicate() { // from class: org.apache.tika.utils.a
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return str.equals((String) obj);
                }
            })) {
                metadata.add(property, str);
                return;
            }
            return;
        }
        metadata.add(property, str);
    }
}
