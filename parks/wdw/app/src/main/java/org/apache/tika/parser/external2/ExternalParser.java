package org.apache.tika.parser.external2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.io.input.g;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.config.Param;
import org.apache.tika.config.TikaTaskTimeout;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.ExternalProcess;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.EmptyParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.sax.BodyContentHandler;
import org.apache.tika.sax.XHTMLContentHandler;
import org.apache.tika.utils.FileProcessResult;
import org.apache.tika.utils.ProcessUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes9.dex */
public class ExternalParser implements Parser, Initializable {
    public static final long DEFAULT_TIMEOUT_MS = 60000;
    public static final String INPUT_FILE_TOKEN = "${INPUT_FILE}";
    public static final String OUTPUT_FILE_TOKEN = "${OUTPUT_FILE}";
    private static Pattern INPUT_TOKEN_MATCHER = Pattern.compile("\\$\\{INPUT_FILE}");
    private static Pattern OUTPUT_TOKEN_MATCHER = Pattern.compile("\\$\\{OUTPUT_FILE}");
    private static final Logger LOG = LoggerFactory.getLogger(ExternalParser.class);
    private Set<MediaType> supportedTypes = new HashSet();
    private List<String> commandLine = new ArrayList();
    private Parser outputParser = EmptyParser.INSTANCE;
    private boolean returnStdout = false;
    private boolean returnStderr = true;
    private long timeoutMs = 60000;
    private int maxStdErr = PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS;
    private int maxStdOut = PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void handleOutput(FileProcessResult fileProcessResult, Path path, XHTMLContentHandler xHTMLContentHandler, Metadata metadata, ParseContext parseContext) throws TikaException, SAXException, IOException {
        if (this.outputParser == EmptyParser.INSTANCE) {
            if (path == null) {
                xHTMLContentHandler.characters(fileProcessResult.getStdout());
                return;
            }
            BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path);
            try {
                for (String line = bufferedReaderNewBufferedReader.readLine(); line != null; line = bufferedReaderNewBufferedReader.readLine()) {
                    xHTMLContentHandler.characters(line);
                    xHTMLContentHandler.newline();
                }
                bufferedReaderNewBufferedReader.close();
                return;
            } catch (Throwable th) {
                if (bufferedReaderNewBufferedReader != null) {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (path != null) {
            g gVar = TikaInputStream.get(path);
            try {
                this.outputParser.parse(gVar, new BodyContentHandler(xHTMLContentHandler), metadata, parseContext);
                if (gVar != null) {
                    gVar.close();
                    return;
                }
                return;
            } catch (Throwable th3) {
                if (gVar != null) {
                    try {
                        gVar.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
        g gVar2 = TikaInputStream.get(fileProcessResult.getStdout().getBytes(StandardCharsets.UTF_8));
        try {
            this.outputParser.parse(gVar2, new BodyContentHandler(xHTMLContentHandler), metadata, parseContext);
            if (gVar2 != null) {
                gVar2.close();
            }
        } catch (Throwable th5) {
            if (gVar2 != null) {
                try {
                    gVar2.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }

    @Override // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler) throws TikaConfigException {
        if (this.supportedTypes.size() == 0) {
            throw new TikaConfigException("supportedTypes size must be > 0");
        }
        if (this.commandLine.isEmpty()) {
            throw new TikaConfigException("commandLine is empty?!");
        }
        if (this.outputParser == EmptyParser.INSTANCE) {
            LOG.debug("no parser selected for the output; contents will be written to the content handler");
        }
    }

    public Parser getOutputParser() {
        return this.outputParser;
    }

    @Override // org.apache.tika.parser.Parser
    public Set<MediaType> getSupportedTypes(ParseContext parseContext) {
        return this.supportedTypes;
    }

    @Override // org.apache.tika.config.Initializable
    public void initialize(Map<String, Param> map) throws TikaConfigException {
    }

    @Override // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream, ContentHandler contentHandler, Metadata metadata, ParseContext parseContext) throws Throwable {
        Throwable th;
        Throwable th2;
        FileProcessResult fileProcessResultExecute;
        Path pathCreateTempFile = null;
        try {
            TemporaryResources temporaryResources = new TemporaryResources();
            try {
                Path path = TikaInputStream.get(inputStream, temporaryResources, metadata).getPath();
                ArrayList arrayList = new ArrayList();
                Matcher matcher = INPUT_TOKEN_MATCHER.matcher("");
                Matcher matcher2 = OUTPUT_TOKEN_MATCHER.matcher("");
                boolean z = false;
                for (String str : this.commandLine) {
                    if (matcher.reset(str).find()) {
                        arrayList.add(str.replace(INPUT_FILE_TOKEN, ProcessUtils.escapeCommandLine(path.toAbsolutePath().toString())));
                    } else if (matcher2.reset(str).find()) {
                        pathCreateTempFile = Files.createTempFile("tika-external2-", "", new FileAttribute[0]);
                        arrayList.add(str.replace(OUTPUT_FILE_TOKEN, ProcessUtils.escapeCommandLine(pathCreateTempFile.toAbsolutePath().toString())));
                        z = true;
                    } else {
                        arrayList.add(str);
                    }
                }
                long timeoutMillis = TikaTaskTimeout.getTimeoutMillis(parseContext, this.timeoutMs);
                if (z) {
                    fileProcessResultExecute = ProcessUtils.execute(new ProcessBuilder(arrayList), timeoutMillis, this.maxStdOut, this.maxStdErr);
                } else {
                    pathCreateTempFile = Files.createTempFile("tika-external2-", "", new FileAttribute[0]);
                    fileProcessResultExecute = ProcessUtils.execute(new ProcessBuilder(arrayList), timeoutMillis, pathCreateTempFile, this.maxStdErr);
                }
                Path path2 = pathCreateTempFile;
                FileProcessResult fileProcessResult = fileProcessResultExecute;
                try {
                    metadata.set(ExternalProcess.IS_TIMEOUT, fileProcessResult.isTimeout());
                    metadata.set(ExternalProcess.EXIT_VALUE, fileProcessResult.getExitValue());
                    metadata.set(ExternalProcess.STD_OUT_LENGTH, fileProcessResult.getStdoutLength());
                    metadata.set(ExternalProcess.STD_OUT_IS_TRUNCATED, fileProcessResult.isStdoutTruncated());
                    metadata.set(ExternalProcess.STD_ERR_LENGTH, fileProcessResult.getStderrLength());
                    metadata.set(ExternalProcess.STD_ERR_IS_TRUNCATED, fileProcessResult.isStderrTruncated());
                    if (this.returnStdout) {
                        metadata.set(ExternalProcess.STD_OUT, fileProcessResult.getStdout());
                    }
                    if (this.returnStderr) {
                        metadata.set(ExternalProcess.STD_ERR, fileProcessResult.getStderr());
                    }
                    XHTMLContentHandler xHTMLContentHandler = new XHTMLContentHandler(contentHandler, metadata);
                    xHTMLContentHandler.startDocument();
                    handleOutput(fileProcessResult, path2, xHTMLContentHandler, metadata, parseContext);
                    xHTMLContentHandler.endDocument();
                    try {
                        temporaryResources.close();
                        if (path2 != null) {
                            Files.delete(path2);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        pathCreateTempFile = path2;
                        if (pathCreateTempFile == null) {
                            throw th;
                        }
                        Files.delete(pathCreateTempFile);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    pathCreateTempFile = path2;
                    try {
                        temporaryResources.close();
                        throw th2;
                    } catch (Throwable th5) {
                        th2.addSuppressed(th5);
                        throw th2;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Field
    public void setCommandLine(List<String> list) {
        this.commandLine = list;
    }

    @Field
    public void setMaxStdErr(int i) {
        this.maxStdErr = i;
    }

    @Field
    public void setMaxStdOut(int i) {
        this.maxStdOut = i;
    }

    @Field
    public void setOutputParser(Parser parser) {
        this.outputParser = parser;
    }

    @Field
    public void setReturnStderr(boolean z) {
        this.returnStderr = z;
    }

    @Field
    public void setReturnStdout(boolean z) {
        this.returnStdout = z;
    }

    @Field
    public void setSupportedTypes(List<String> list) {
        if (this.supportedTypes.size() > 0) {
            throw new IllegalStateException("can't set supportedTypes after initialization");
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.supportedTypes.add(MediaType.parse(it.next()));
        }
    }

    @Field
    public void setTimeoutMs(long j) {
        this.timeoutMs = j;
    }
}
