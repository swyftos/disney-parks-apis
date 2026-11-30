package org.apache.tika.pipes;

import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.UnsynchronizedByteArrayInputStream;
import org.apache.commons.io.output.UnsynchronizedByteArrayOutputStream;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.detect.Detector;
import org.apache.tika.exception.EncryptedDocumentException;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.extractor.BasicEmbeddedDocumentBytesHandler;
import org.apache.tika.extractor.DocumentSelector;
import org.apache.tika.extractor.EmbeddedDocumentByteStoreExtractorFactory;
import org.apache.tika.extractor.EmbeddedDocumentBytesHandler;
import org.apache.tika.extractor.EmbeddedDocumentExtractor;
import org.apache.tika.extractor.EmbeddedDocumentExtractorFactory;
import org.apache.tika.extractor.RUnpackExtractor;
import org.apache.tika.extractor.RUnpackExtractorFactory;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.metadata.filter.MetadataFilter;
import org.apache.tika.metadata.listfilter.MetadataListFilter;
import org.apache.tika.metadata.listfilter.NoOpListFilter;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.DigestingParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.RecursiveParserWrapper;
import org.apache.tika.pipes.emitter.EmitData;
import org.apache.tika.pipes.emitter.EmitKey;
import org.apache.tika.pipes.emitter.Emitter;
import org.apache.tika.pipes.emitter.EmitterManager;
import org.apache.tika.pipes.emitter.StreamEmitter;
import org.apache.tika.pipes.emitter.TikaEmitterException;
import org.apache.tika.pipes.extractor.EmbeddedDocumentBytesConfig;
import org.apache.tika.pipes.extractor.EmittingEmbeddedDocumentBytesHandler;
import org.apache.tika.pipes.fetcher.Fetcher;
import org.apache.tika.pipes.fetcher.FetcherManager;
import org.apache.tika.sax.BasicContentHandlerFactory;
import org.apache.tika.sax.RecursiveParserWrapperHandler;
import org.apache.tika.utils.ExceptionUtils;
import org.apache.tika.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class PipesServer implements Runnable {
    private static final Logger LOG = LoggerFactory.getLogger(PipesServer.class);
    public static final int TIMEOUT_EXIT_CODE = 17;
    private Parser autoDetectParser;
    private Detector detector;
    private DigestingParser.Digester digester;
    private EmitterManager emitterManager;
    private FetcherManager fetcherManager;
    private final DataInputStream input;
    private final long maxForEmitBatchBytes;
    private final DataOutputStream output;
    private Parser rMetaParser;
    private final long serverParseTimeoutMillis;
    private final long serverWaitTimeoutMillis;
    private TikaConfig tikaConfig;
    private final Path tikaConfigPath;
    private final Object[] lock = new Object[0];
    private long checkForTimeoutMs = 1000;
    private volatile boolean parsing = false;
    private volatile long since = System.currentTimeMillis();

    public enum STATUS {
        READY,
        CALL,
        PING,
        FAILED_TO_START,
        FETCHER_NOT_FOUND,
        EMITTER_NOT_FOUND,
        FETCHER_INITIALIZATION_EXCEPTION,
        FETCH_EXCEPTION,
        PARSE_SUCCESS,
        PARSE_EXCEPTION_NO_EMIT,
        EMIT_SUCCESS,
        EMIT_SUCCESS_PARSE_EXCEPTION,
        EMIT_EXCEPTION,
        OOM,
        TIMEOUT,
        EMPTY_OUTPUT,
        INTERMEDIATE_RESULT;

        byte getByte() {
            return (byte) (ordinal() + 1);
        }

        public static STATUS lookup(int i) {
            int i2 = i - 1;
            if (i2 < 0) {
                throw new IllegalArgumentException("byte must be > 0");
            }
            STATUS[] statusArrValues = values();
            if (i2 >= statusArrValues.length) {
                throw new IllegalArgumentException("byte with index " + i2 + " must be < " + statusArrValues.length);
            }
            return statusArrValues[i2];
        }
    }

    public PipesServer(Path path, InputStream inputStream, PrintStream printStream, long j, long j2, long j3) throws TikaException, SAXException, IOException {
        this.tikaConfigPath = path;
        this.input = new DataInputStream(inputStream);
        this.output = new DataOutputStream(printStream);
        this.maxForEmitBatchBytes = j;
        this.serverParseTimeoutMillis = j2;
        this.serverWaitTimeoutMillis = j3;
    }

    public static void main(String[] strArr) throws Exception {
        try {
            PipesServer pipesServer = new PipesServer(Paths.get(strArr[0], new String[0]), System.in, System.out, Long.parseLong(strArr[1]), Long.parseLong(strArr[2]), Long.parseLong(strArr[3]));
            System.setIn(UnsynchronizedByteArrayInputStream.builder().setByteArray(new byte[0]).get());
            System.setOut(System.err);
            Thread thread = new Thread(pipesServer, "Tika Watchdog");
            thread.setDaemon(true);
            thread.start();
            pipesServer.processRequests();
        } finally {
            LOG.info("server shutting down");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                synchronized (this.lock) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.since;
                    if (this.parsing && jCurrentTimeMillis > this.serverParseTimeoutMillis) {
                        LOG.warn("timeout server; elapsed {}  with {}", Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.serverParseTimeoutMillis));
                        exit(17);
                    } else if (!this.parsing) {
                        long j = this.serverWaitTimeoutMillis;
                        if (j > 0 && jCurrentTimeMillis > j) {
                            LOG.info("closing down from inactivity");
                            exit(0);
                        }
                    }
                }
                Thread.sleep(this.checkForTimeoutMs);
            } catch (InterruptedException unused) {
                LOG.debug("interrupted");
                return;
            }
        }
    }

    public void processRequests() {
        Logger logger = LOG;
        logger.debug("processing requests");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            initializeResources();
            if (logger.isTraceEnabled()) {
                logger.trace("timer -- initialize parser and other resources: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
            logger.debug("pipes server initialized");
            try {
                write(STATUS.READY);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                while (true) {
                    int i = this.input.read();
                    if (i == -1) {
                        LOG.warn("received -1 from client; shutting down");
                        exit(1);
                    } else if (i == STATUS.PING.getByte()) {
                        Logger logger2 = LOG;
                        if (logger2.isTraceEnabled()) {
                            logger2.trace("timer -- ping: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                        }
                        write(STATUS.PING);
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                    } else {
                        if (i != STATUS.CALL.getByte()) {
                            break;
                        }
                        parseOne();
                        Logger logger3 = LOG;
                        if (logger3.isTraceEnabled()) {
                            logger3.trace("timer -- parse one: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                        }
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                    }
                    this.output.flush();
                }
                throw new IllegalStateException("Unexpected request");
            } catch (Throwable th) {
                LOG.error("main loop error (did the forking process shut down?)", th);
                exit(1);
                System.err.flush();
            }
        } catch (Throwable th2) {
            LOG.error("couldn't initialize parser", th2);
            try {
                this.output.writeByte(STATUS.FAILED_TO_START.getByte());
                this.output.flush();
            } catch (IOException e) {
                LOG.warn("couldn't notify of failure to start", e);
            }
        }
    }

    private boolean metadataIsEmpty(List<Metadata> list) {
        return list == null || list.size() == 0;
    }

    private String getContainerStacktrace(FetchEmitTuple fetchEmitTuple, List<Metadata> list) {
        String str;
        return (metadataIsEmpty(list) || (str = list.get(0).get(TikaCoreProperties.CONTAINER_EXCEPTION)) == null) ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016 A[Catch: IOException | TikaEmitterException -> 0x0039, TRY_LEAVE, TryCatch #1 {IOException | TikaEmitterException -> 0x0039, blocks: (B:4:0x000c, B:6:0x0012, B:7:0x0016), top: B:21:0x000c }] */
    private void emit(String str, EmitKey emitKey, boolean z, MetadataListAndEmbeddedBytes metadataListAndEmbeddedBytes, String str2, ParseContext parseContext) {
        try {
            Emitter emitter = this.emitterManager.getEmitter(emitKey.getEmitterName());
            if (z) {
                try {
                    if (metadataListAndEmbeddedBytes.toBePackagedForStreamEmitter()) {
                        emitContentsAndBytes(emitter, emitKey, metadataListAndEmbeddedBytes);
                    } else {
                        emitter.emit(emitKey.getEmitKey(), metadataListAndEmbeddedBytes.getMetadataList(), parseContext);
                    }
                } catch (IOException | TikaEmitterException e) {
                    LOG.warn("emit exception", e);
                    write(STATUS.EMIT_EXCEPTION, ExceptionUtils.getStackTrace(e).getBytes(StandardCharsets.UTF_8));
                    return;
                }
            } else {
                emitter.emit(emitKey.getEmitKey(), metadataListAndEmbeddedBytes.getMetadataList(), parseContext);
            }
            if (StringUtils.isBlank(str2)) {
                write(STATUS.EMIT_SUCCESS);
            } else {
                write(STATUS.EMIT_SUCCESS_PARSE_EXCEPTION, str2.getBytes(StandardCharsets.UTF_8));
            }
        } catch (IllegalArgumentException unused) {
            String noEmitterMsg = getNoEmitterMsg(str);
            LOG.warn(noEmitterMsg);
            write(STATUS.EMITTER_NOT_FOUND, noEmitterMsg);
        }
    }

    private void emitContentsAndBytes(Emitter emitter, EmitKey emitKey, MetadataListAndEmbeddedBytes metadataListAndEmbeddedBytes) {
        if (!(emitter instanceof StreamEmitter)) {
            throw new IllegalArgumentException("The emitter for embedded document byte store must be a StreamEmitter. I see: " + String.valueOf(emitter.getClass()));
        }
        throw new UnsupportedOperationException("this is not yet implemented");
    }

    private void parseOne() {
        synchronized (this.lock) {
            this.parsing = true;
            this.since = System.currentTimeMillis();
        }
        FetchEmitTuple fetchEmitTuple = null;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                fetchEmitTuple = readFetchEmitTuple();
                Logger logger = LOG;
                if (logger.isTraceEnabled()) {
                    logger.trace("timer -- read fetchEmitTuple: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                actuallyParse(fetchEmitTuple);
                if (logger.isTraceEnabled()) {
                    logger.trace("timer -- actually parsed: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                }
                synchronized (this.lock) {
                    this.parsing = false;
                    this.since = System.currentTimeMillis();
                }
            } catch (OutOfMemoryError e) {
                handleOOM(fetchEmitTuple.getId(), e);
                synchronized (this.lock) {
                    this.parsing = false;
                    this.since = System.currentTimeMillis();
                }
            }
        } catch (Throwable th) {
            synchronized (this.lock) {
                this.parsing = false;
                this.since = System.currentTimeMillis();
                throw th;
            }
        }
    }

    private void actuallyParse(FetchEmitTuple fetchEmitTuple) throws Throwable {
        MetadataListAndEmbeddedBytes fromTuple;
        EmbeddedDocumentBytesHandler embeddedDocumentBytesHandler;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Fetcher fetcher = getFetcher(fetchEmitTuple);
        if (fetcher == null) {
            return;
        }
        Logger logger = LOG;
        if (logger.isTraceEnabled()) {
            logger.trace("timer -- got fetcher: {}ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            fromTuple = parseFromTuple(fetchEmitTuple, fetcher);
            try {
                if (logger.isTraceEnabled()) {
                    logger.trace("timer -- to parse: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                }
                try {
                    if (fromTuple == null || metadataIsEmpty(fromTuple.getMetadataList())) {
                        write(STATUS.EMPTY_OUTPUT);
                        if (fromTuple == null || !fromTuple.hasEmbeddedDocumentByteStore() || !(fromTuple.getEmbeddedDocumentBytesHandler() instanceof Closeable)) {
                            return;
                        } else {
                            embeddedDocumentBytesHandler = fromTuple.getEmbeddedDocumentBytesHandler();
                        }
                    } else {
                        emitParseData(fetchEmitTuple, fromTuple);
                        if (fromTuple == null || !fromTuple.hasEmbeddedDocumentByteStore() || !(fromTuple.getEmbeddedDocumentBytesHandler() instanceof Closeable)) {
                            return;
                        } else {
                            embeddedDocumentBytesHandler = fromTuple.getEmbeddedDocumentBytesHandler();
                        }
                    }
                    embeddedDocumentBytesHandler.close();
                } catch (IOException e) {
                    LOG.warn("problem closing embedded document byte store", e);
                }
            } catch (Throwable th) {
                th = th;
                if (fromTuple != null && fromTuple.hasEmbeddedDocumentByteStore() && (fromTuple.getEmbeddedDocumentBytesHandler() instanceof Closeable)) {
                    try {
                        fromTuple.getEmbeddedDocumentBytesHandler().close();
                    } catch (IOException e2) {
                        LOG.warn("problem closing embedded document byte store", e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fromTuple = null;
        }
    }

    private void emitParseData(FetchEmitTuple fetchEmitTuple, MetadataListAndEmbeddedBytes metadataListAndEmbeddedBytes) {
        EmitKey emitKey;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String containerStacktrace = getContainerStacktrace(fetchEmitTuple, metadataListAndEmbeddedBytes.getMetadataList());
        filterMetadata(fetchEmitTuple, metadataListAndEmbeddedBytes.getMetadataList());
        filterMetadataList(fetchEmitTuple, metadataListAndEmbeddedBytes);
        ParseContext parseContext = fetchEmitTuple.getParseContext();
        FetchEmitTuple.ON_PARSE_EXCEPTION onParseException = fetchEmitTuple.getOnParseException();
        EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig = (EmbeddedDocumentBytesConfig) parseContext.get(EmbeddedDocumentBytesConfig.class);
        if (StringUtils.isBlank(containerStacktrace) || onParseException == FetchEmitTuple.ON_PARSE_EXCEPTION.EMIT) {
            injectUserMetadata(fetchEmitTuple.getMetadata(), metadataListAndEmbeddedBytes.getMetadataList());
            EmitKey emitKey2 = fetchEmitTuple.getEmitKey();
            if (StringUtils.isBlank(emitKey2.getEmitKey())) {
                EmitKey emitKey3 = new EmitKey(emitKey2.getEmitterName(), fetchEmitTuple.getFetchKey().getFetchKey());
                fetchEmitTuple.setEmitKey(emitKey3);
                emitKey = emitKey3;
            } else {
                emitKey = emitKey2;
            }
            EmitData emitData = new EmitData(fetchEmitTuple.getEmitKey(), metadataListAndEmbeddedBytes.getMetadataList(), containerStacktrace);
            if (embeddedDocumentBytesConfig.isExtractEmbeddedDocumentBytes() && metadataListAndEmbeddedBytes.toBePackagedForStreamEmitter()) {
                emit(fetchEmitTuple.getId(), emitKey, embeddedDocumentBytesConfig.isExtractEmbeddedDocumentBytes(), metadataListAndEmbeddedBytes, containerStacktrace, parseContext);
            } else if (this.maxForEmitBatchBytes >= 0 && emitData.getEstimatedSizeBytes() >= this.maxForEmitBatchBytes) {
                emit(fetchEmitTuple.getId(), emitKey, embeddedDocumentBytesConfig.isExtractEmbeddedDocumentBytes(), metadataListAndEmbeddedBytes, containerStacktrace, parseContext);
            } else {
                write(emitData);
            }
            Logger logger = LOG;
            if (logger.isTraceEnabled()) {
                logger.trace("timer -- emitted: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
            return;
        }
        write(STATUS.PARSE_EXCEPTION_NO_EMIT, containerStacktrace);
    }

    private void filterMetadata(FetchEmitTuple fetchEmitTuple, List<Metadata> list) {
        MetadataFilter metadataFilter = (MetadataFilter) fetchEmitTuple.getParseContext().get(MetadataFilter.class);
        if (metadataFilter == null) {
            metadataFilter = this.tikaConfig.getMetadataFilter();
        }
        Iterator<Metadata> it = list.iterator();
        while (it.hasNext()) {
            try {
                metadataFilter.filter(it.next());
            } catch (TikaException e) {
                LOG.warn("failed to filter metadata", e);
            }
        }
    }

    private void filterMetadataList(FetchEmitTuple fetchEmitTuple, MetadataListAndEmbeddedBytes metadataListAndEmbeddedBytes) {
        MetadataListFilter metadataListFilter = (MetadataListFilter) fetchEmitTuple.getParseContext().get(MetadataListFilter.class);
        if (metadataListFilter == null) {
            metadataListFilter = this.tikaConfig.getMetadataListFilter();
        }
        if (metadataListFilter instanceof NoOpListFilter) {
            return;
        }
        try {
            metadataListAndEmbeddedBytes.filter(metadataListFilter);
        } catch (TikaException e) {
            LOG.warn("failed to filter metadata list", e);
        }
    }

    private Fetcher getFetcher(FetchEmitTuple fetchEmitTuple) {
        try {
            return this.fetcherManager.getFetcher(fetchEmitTuple.getFetchKey().getFetcherName());
        } catch (IOException | TikaException e) {
            LOG.warn("Couldn't initialize fetcher for fetch id '" + fetchEmitTuple.getId() + "'", e);
            write(STATUS.FETCHER_INITIALIZATION_EXCEPTION, ExceptionUtils.getStackTrace(e));
            return null;
        } catch (IllegalArgumentException unused) {
            String noFetcherMsg = getNoFetcherMsg(fetchEmitTuple.getFetchKey().getFetcherName());
            LOG.warn(noFetcherMsg);
            write(STATUS.FETCHER_NOT_FOUND, noFetcherMsg);
            return null;
        }
    }

    protected MetadataListAndEmbeddedBytes parseFromTuple(FetchEmitTuple fetchEmitTuple, Fetcher fetcher) {
        Metadata metadata = new Metadata();
        try {
            try {
                InputStream inputStreamFetch = fetcher.fetch(fetchEmitTuple.getFetchKey().getFetchKey(), metadata, fetchEmitTuple.getParseContext());
                try {
                    MetadataListAndEmbeddedBytes withStream = parseWithStream(fetchEmitTuple, inputStreamFetch, metadata);
                    if (inputStreamFetch != null) {
                        inputStreamFetch.close();
                    }
                    return withStream;
                } catch (Throwable th) {
                    if (inputStreamFetch != null) {
                        try {
                            inputStreamFetch.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException | TikaException e) {
                LOG.warn("fetch exception " + fetchEmitTuple.getId(), e);
                write(STATUS.FETCH_EXCEPTION, ExceptionUtils.getStackTrace(e));
                return null;
            }
        } catch (SecurityException e2) {
            LOG.error("security exception " + fetchEmitTuple.getId(), e2);
            throw e2;
        }
    }

    private String getNoFetcherMsg(String str) {
        StringBuilder sb = new StringBuilder("Fetcher '");
        sb.append(str).append("' not found.\nThe configured FetcherManager supports:");
        int i = 0;
        for (String str2 : this.fetcherManager.getSupported()) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(str2);
            i = i2;
        }
        return sb.toString();
    }

    private String getNoEmitterMsg(String str) {
        StringBuilder sb = new StringBuilder("Emitter '");
        sb.append(str).append("' not found.\nThe configured emitterManager supports:");
        int i = 0;
        for (String str2 : this.emitterManager.getSupported()) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(str2);
            i = i2;
        }
        return sb.toString();
    }

    private void handleOOM(String str, OutOfMemoryError outOfMemoryError) {
        write(STATUS.OOM);
        LOG.error("oom: " + str, outOfMemoryError);
        exit(1);
    }

    private MetadataListAndEmbeddedBytes parseWithStream(FetchEmitTuple fetchEmitTuple, InputStream inputStream, Metadata metadata) throws TikaConfigException {
        List<Metadata> concatenated;
        ParseContext parseContext = setupParseContext(fetchEmitTuple);
        HandlerConfig handlerConfig = (HandlerConfig) parseContext.get(HandlerConfig.class);
        if (handlerConfig.getParseMode() == HandlerConfig.PARSE_MODE.RMETA) {
            concatenated = parseRecursive(fetchEmitTuple, handlerConfig, inputStream, metadata, parseContext);
        } else {
            concatenated = parseConcatenated(fetchEmitTuple, handlerConfig, inputStream, metadata, parseContext);
        }
        return new MetadataListAndEmbeddedBytes(concatenated, (EmbeddedDocumentBytesHandler) parseContext.get(EmbeddedDocumentBytesHandler.class));
    }

    private ParseContext setupParseContext(FetchEmitTuple fetchEmitTuple) throws TikaConfigException {
        ParseContext parseContext = fetchEmitTuple.getParseContext();
        if (parseContext.get(HandlerConfig.class) == null) {
            parseContext.set(HandlerConfig.class, HandlerConfig.DEFAULT_HANDLER_CONFIG);
        }
        EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig = (EmbeddedDocumentBytesConfig) parseContext.get(EmbeddedDocumentBytesConfig.class);
        if (embeddedDocumentBytesConfig == null) {
            parseContext.set(EmbeddedDocumentBytesConfig.class, EmbeddedDocumentBytesConfig.SKIP);
            return parseContext;
        }
        EmbeddedDocumentExtractorFactory embeddedDocumentExtractorFactory = ((AutoDetectParser) this.autoDetectParser).getAutoDetectParserConfig().getEmbeddedDocumentExtractorFactory();
        if (embeddedDocumentExtractorFactory == null) {
            parseContext.set(EmbeddedDocumentExtractor.class, new RUnpackExtractor(parseContext, RUnpackExtractorFactory.DEFAULT_MAX_EMBEDDED_BYTES_FOR_EXTRACTION));
        } else if (!(embeddedDocumentExtractorFactory instanceof EmbeddedDocumentByteStoreExtractorFactory)) {
            throw new TikaConfigException("EmbeddedDocumentExtractorFactory must be an instance of EmbeddedDocumentByteStoreExtractorFactory if you wantto extract embedded bytes! I see this embedded doc factory: " + String.valueOf(embeddedDocumentExtractorFactory.getClass()) + "and a request: " + String.valueOf(embeddedDocumentBytesConfig));
        }
        if (!StringUtils.isBlank(embeddedDocumentBytesConfig.getEmitter())) {
            parseContext.set(EmbeddedDocumentBytesHandler.class, new EmittingEmbeddedDocumentBytesHandler(fetchEmitTuple, this.emitterManager));
            return parseContext;
        }
        parseContext.set(EmbeddedDocumentBytesHandler.class, new BasicEmbeddedDocumentBytesHandler(embeddedDocumentBytesConfig));
        return parseContext;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0106 A[PHI: r12
  0x0106: PHI (r12v3 org.slf4j.Logger) = (r12v1 org.slf4j.Logger), (r12v2 org.slf4j.Logger), (r12v4 org.slf4j.Logger) binds: [B:15:0x0087, B:34:0x0104, B:26:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    private List<Metadata> parseConcatenated(FetchEmitTuple fetchEmitTuple, HandlerConfig handlerConfig, InputStream inputStream, Metadata metadata, ParseContext parseContext) {
        Logger logger;
        ContentHandler newContentHandler = new BasicContentHandlerFactory(handlerConfig.getType(), handlerConfig.getWriteLimit(), handlerConfig.isThrowOnWriteLimitReached(), parseContext).getNewContentHandler();
        parseContext.set(DocumentSelector.class, new DocumentSelector(handlerConfig) { // from class: org.apache.tika.pipes.PipesServer.1
            int embedded = 0;
            final int maxEmbedded;
            final /* synthetic */ HandlerConfig val$handlerConfig;

            {
                this.val$handlerConfig = handlerConfig;
                this.maxEmbedded = handlerConfig.maxEmbeddedResources;
            }

            @Override // org.apache.tika.extractor.DocumentSelector
            public boolean select(Metadata metadata2) {
                int i = this.maxEmbedded;
                if (i < 0) {
                    return true;
                }
                int i2 = this.embedded;
                this.embedded = i2 + 1;
                return i2 < i;
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        preParse(fetchEmitTuple, inputStream, metadata, parseContext);
        try {
            try {
                try {
                    try {
                        this.autoDetectParser.parse(inputStream, newContentHandler, metadata, parseContext);
                        metadata.add(TikaCoreProperties.TIKA_CONTENT, newContentHandler.toString());
                        Logger logger2 = LOG;
                        if (logger2.isTraceEnabled()) {
                            logger2.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        }
                    } catch (SecurityException e) {
                        LOG.warn("security exception:" + fetchEmitTuple.getId(), e);
                        throw e;
                    }
                } catch (EncryptedDocumentException e2) {
                    String stackTrace = ExceptionUtils.getStackTrace(e2);
                    logger = LOG;
                    logger.warn("encrypted document:" + fetchEmitTuple.getId(), e2);
                    metadata.add(TikaCoreProperties.TIKA_CONTENT, newContentHandler.toString());
                    if (stackTrace != null) {
                        metadata.add(TikaCoreProperties.CONTAINER_EXCEPTION, stackTrace);
                    }
                    if (logger.isTraceEnabled()) {
                        logger.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                }
            } catch (SAXException e3) {
                String stackTrace2 = ExceptionUtils.getStackTrace(e3);
                logger = LOG;
                logger.warn("sax problem:" + fetchEmitTuple.getId(), e3);
                metadata.add(TikaCoreProperties.TIKA_CONTENT, newContentHandler.toString());
                if (stackTrace2 != null) {
                    metadata.add(TikaCoreProperties.CONTAINER_EXCEPTION, stackTrace2);
                }
                if (logger.isTraceEnabled()) {
                    logger.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
            } catch (Exception e4) {
                String stackTrace3 = ExceptionUtils.getStackTrace(e4);
                logger = LOG;
                logger.warn("parse exception: " + fetchEmitTuple.getId(), e4);
                metadata.add(TikaCoreProperties.TIKA_CONTENT, newContentHandler.toString());
                if (stackTrace3 != null) {
                    metadata.add(TikaCoreProperties.CONTAINER_EXCEPTION, stackTrace3);
                }
                if (logger.isTraceEnabled()) {
                    logger.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
            }
            return Collections.singletonList(metadata);
        } catch (Throwable th) {
            metadata.add(TikaCoreProperties.TIKA_CONTENT, newContentHandler.toString());
            if (0 != 0) {
                metadata.add(TikaCoreProperties.CONTAINER_EXCEPTION, (String) null);
            }
            Logger logger3 = LOG;
            if (logger3.isTraceEnabled()) {
                logger3.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ba A[PHI: r12
  0x00ba: PHI (r12v5 org.slf4j.Logger) = (r12v2 org.slf4j.Logger), (r12v4 org.slf4j.Logger), (r12v6 org.slf4j.Logger) binds: [B:20:0x009a, B:25:0x00b8, B:12:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    private List<Metadata> parseRecursive(FetchEmitTuple fetchEmitTuple, HandlerConfig handlerConfig, InputStream inputStream, Metadata metadata, ParseContext parseContext) {
        Logger logger;
        RecursiveParserWrapperHandler recursiveParserWrapperHandler = new RecursiveParserWrapperHandler(new BasicContentHandlerFactory(handlerConfig.getType(), handlerConfig.getWriteLimit(), handlerConfig.isThrowOnWriteLimitReached(), parseContext), handlerConfig.getMaxEmbeddedResources());
        long jCurrentTimeMillis = System.currentTimeMillis();
        preParse(fetchEmitTuple, inputStream, metadata, parseContext);
        try {
            try {
                try {
                    try {
                        this.rMetaParser.parse(inputStream, recursiveParserWrapperHandler, metadata, parseContext);
                        Logger logger2 = LOG;
                        if (logger2.isTraceEnabled()) {
                            logger2.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        }
                    } catch (Exception e) {
                        logger = LOG;
                        logger.warn("parse exception: " + fetchEmitTuple.getId(), e);
                        if (logger.isTraceEnabled()) {
                            logger.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        }
                    }
                } catch (SAXException e2) {
                    logger = LOG;
                    logger.warn("sax problem:" + fetchEmitTuple.getId(), e2);
                    if (logger.isTraceEnabled()) {
                        logger.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                }
            } catch (SecurityException e3) {
                LOG.warn("security exception:" + fetchEmitTuple.getId(), e3);
                throw e3;
            } catch (EncryptedDocumentException e4) {
                logger = LOG;
                logger.warn("encrypted document:" + fetchEmitTuple.getId(), e4);
                if (logger.isTraceEnabled()) {
                    logger.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
            }
            return recursiveParserWrapperHandler.getMetadataList();
        } catch (Throwable th) {
            Logger logger3 = LOG;
            if (logger3.isTraceEnabled()) {
                logger3.trace("timer -- parse only time: {} ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
            throw th;
        }
    }

    private void preParse(FetchEmitTuple fetchEmitTuple, InputStream inputStream, Metadata metadata, ParseContext parseContext) {
        try {
            TikaInputStream tikaInputStreamCast = TikaInputStream.cast(inputStream);
            if (tikaInputStreamCast == null) {
                tikaInputStreamCast = TikaInputStream.get(inputStream, (TemporaryResources) null, metadata);
            }
            _preParse(fetchEmitTuple, tikaInputStreamCast, metadata, parseContext);
            IOUtils.closeQuietly((Closeable) null);
            writeIntermediate(fetchEmitTuple.getEmitKey(), metadata);
        } catch (Throwable th) {
            IOUtils.closeQuietly((Closeable) null);
            throw th;
        }
    }

    private void _preParse(FetchEmitTuple fetchEmitTuple, TikaInputStream tikaInputStream, Metadata metadata, ParseContext parseContext) {
        DigestingParser.Digester digester = this.digester;
        if (digester != null) {
            try {
                digester.digest(tikaInputStream, metadata, parseContext);
            } catch (IOException e) {
                LOG.warn("problem digesting: " + fetchEmitTuple.getId(), e);
            }
        }
        try {
            MediaType mediaTypeDetect = this.detector.detect(tikaInputStream, metadata);
            metadata.set(HttpHeaders.CONTENT_TYPE, mediaTypeDetect.toString());
            metadata.set(TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE, mediaTypeDetect.toString());
        } catch (IOException e2) {
            LOG.warn("problem detecting: " + fetchEmitTuple.getId(), e2);
        }
        EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig = (EmbeddedDocumentBytesConfig) parseContext.get(EmbeddedDocumentBytesConfig.class);
        if (embeddedDocumentBytesConfig == null || !embeddedDocumentBytesConfig.isIncludeOriginal()) {
            return;
        }
        EmbeddedDocumentBytesHandler embeddedDocumentBytesHandler = (EmbeddedDocumentBytesHandler) parseContext.get(EmbeddedDocumentBytesHandler.class);
        try {
            InputStream inputStreamNewInputStream = Files.newInputStream(tikaInputStream.getPath(), new OpenOption[0]);
            try {
                embeddedDocumentBytesHandler.add(0, metadata, inputStreamNewInputStream);
                if (inputStreamNewInputStream != null) {
                    inputStreamNewInputStream.close();
                }
            } catch (Throwable th) {
                if (inputStreamNewInputStream != null) {
                    try {
                        inputStreamNewInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            LOG.warn("problem reading source file into embedded document byte store", e3);
        }
    }

    private void injectUserMetadata(Metadata metadata, List<Metadata> list) {
        for (String str : metadata.names()) {
            list.get(0).set(str, (String) null);
            for (String str2 : metadata.getValues(str)) {
                list.get(0).add(str, str2);
            }
        }
    }

    private void exit(int i) {
        if (i != 0) {
            LOG.error("exiting: {}", Integer.valueOf(i));
        } else {
            LOG.info("exiting: {}", Integer.valueOf(i));
        }
        System.exit(i);
    }

    private FetchEmitTuple readFetchEmitTuple() {
        try {
            byte[] bArr = new byte[this.input.readInt()];
            this.input.readFully(bArr);
            ObjectInputStream objectInputStream = new ObjectInputStream(UnsynchronizedByteArrayInputStream.builder().setByteArray(bArr).get());
            try {
                FetchEmitTuple fetchEmitTuple = (FetchEmitTuple) objectInputStream.readObject();
                objectInputStream.close();
                return fetchEmitTuple;
            } catch (Throwable th) {
                try {
                    objectInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            LOG.error("problem reading tuple", e);
            exit(1);
            return null;
        } catch (ClassNotFoundException e2) {
            LOG.error("can't find class?!", e2);
            exit(1);
            return null;
        }
    }

    protected void initializeResources() throws TikaException, SAXException, IOException {
        this.tikaConfig = new TikaConfig(this.tikaConfigPath);
        this.fetcherManager = FetcherManager.load(this.tikaConfigPath);
        if (this.maxForEmitBatchBytes > -1) {
            this.emitterManager = EmitterManager.load(this.tikaConfigPath);
        } else {
            LOG.debug("'maxForEmitBatchBytes' < 0. Not initializing emitters in PipesServer");
            this.emitterManager = null;
        }
        AutoDetectParser autoDetectParser = new AutoDetectParser(this.tikaConfig);
        this.autoDetectParser = autoDetectParser;
        if (autoDetectParser.getAutoDetectParserConfig().getDigesterFactory() != null) {
            this.digester = ((AutoDetectParser) this.autoDetectParser).getAutoDetectParserConfig().getDigesterFactory().build();
            ((AutoDetectParser) this.autoDetectParser).getAutoDetectParserConfig().getDigesterFactory().setSkipContainerDocument(true);
            if (((AutoDetectParser) this.autoDetectParser).getAutoDetectParserConfig().getEmbeddedDocumentExtractorFactory() == null) {
                ((AutoDetectParser) this.autoDetectParser).getAutoDetectParserConfig().setEmbeddedDocumentExtractorFactory(new RUnpackExtractorFactory());
            }
        }
        this.detector = ((AutoDetectParser) this.autoDetectParser).getDetector();
        this.rMetaParser = new RecursiveParserWrapper(this.autoDetectParser);
    }

    private void writeIntermediate(EmitKey emitKey, Metadata metadata) {
        try {
            UnsynchronizedByteArrayOutputStream unsynchronizedByteArrayOutputStream = UnsynchronizedByteArrayOutputStream.builder().get();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(unsynchronizedByteArrayOutputStream);
            try {
                objectOutputStream.writeObject(metadata);
                objectOutputStream.close();
                write(STATUS.INTERMEDIATE_RESULT, unsynchronizedByteArrayOutputStream.toByteArray());
            } catch (Throwable th) {
                try {
                    objectOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            LOG.error("problem writing intermediate data (forking process shutdown?)", e);
            exit(1);
        }
    }

    private void write(EmitData emitData) {
        try {
            UnsynchronizedByteArrayOutputStream unsynchronizedByteArrayOutputStream = UnsynchronizedByteArrayOutputStream.builder().get();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(unsynchronizedByteArrayOutputStream);
            try {
                objectOutputStream.writeObject(emitData);
                objectOutputStream.close();
                write(STATUS.PARSE_SUCCESS, unsynchronizedByteArrayOutputStream.toByteArray());
            } catch (Throwable th) {
                try {
                    objectOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            LOG.error("problem writing emit data (forking process shutdown?)", e);
            exit(1);
        }
    }

    private void write(STATUS status, String str) {
        write(status, str.getBytes(StandardCharsets.UTF_8));
    }

    private void write(STATUS status, byte[] bArr) {
        try {
            int length = bArr.length;
            this.output.write(status.getByte());
            this.output.writeInt(length);
            this.output.write(bArr);
            this.output.flush();
        } catch (IOException e) {
            LOG.error("problem writing data (forking process shutdown?)", e);
            exit(1);
        }
    }

    private void write(STATUS status) {
        try {
            this.output.write(status.getByte());
            this.output.flush();
        } catch (IOException e) {
            LOG.error("problem writing data (forking process shutdown?)", e);
            exit(1);
        }
    }

    static class MetadataListAndEmbeddedBytes {
        final Optional<EmbeddedDocumentBytesHandler> embeddedDocumentBytesHandler;
        List<Metadata> metadataList;

        public MetadataListAndEmbeddedBytes(List<Metadata> list, EmbeddedDocumentBytesHandler embeddedDocumentBytesHandler) {
            this.metadataList = list;
            this.embeddedDocumentBytesHandler = Optional.ofNullable(embeddedDocumentBytesHandler);
        }

        public List<Metadata> getMetadataList() {
            return this.metadataList;
        }

        public void filter(MetadataListFilter metadataListFilter) throws TikaException {
            this.metadataList = metadataListFilter.filter(this.metadataList);
        }

        public EmbeddedDocumentBytesHandler getEmbeddedDocumentBytesHandler() {
            return this.embeddedDocumentBytesHandler.get();
        }

        public boolean hasEmbeddedDocumentByteStore() {
            return this.embeddedDocumentBytesHandler.isPresent();
        }

        public boolean toBePackagedForStreamEmitter() {
            return !(this.embeddedDocumentBytesHandler.get() instanceof EmittingEmbeddedDocumentBytesHandler);
        }
    }
}
