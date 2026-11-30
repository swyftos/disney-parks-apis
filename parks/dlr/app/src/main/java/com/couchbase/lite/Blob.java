package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4BlobKey;
import com.couchbase.lite.internal.core.C4BlobReadStream;
import com.couchbase.lite.internal.core.C4BlobStore;
import com.couchbase.lite.internal.core.C4BlobWriteStream;
import com.couchbase.lite.internal.fleece.FLEncodable;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.JSONUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Instrumented
public final class Blob implements FLEncodable {
    private static final LogDomain DOMAIN = LogDomain.DATABASE;
    public static final String ENCODER_ARG_DB = "BLOB.db";
    public static final String ENCODER_ARG_QUERY_PARAM = "BLOB.queryParam";
    private static final int MAX_CACHED_CONTENT_LENGTH = 8192;
    static final String META_PROP_TYPE = "@type";
    private static final String MIME_UNKNOWN = "application/octet-stream";
    static final String PROP_CONTENT_TYPE = "content_type";
    static final String PROP_DATA = "data";
    static final String PROP_DIGEST = "digest";
    static final String PROP_LENGTH = "length";
    static final String PROP_REVPOS = "revpos";
    static final String PROP_STUB = "stub";
    static final String TYPE_BLOB = "blob";
    private byte[] blobContent;
    private InputStream blobContentStream;
    private String blobDigest;
    private long blobLength;
    private final String contentType;
    private BaseDatabase database;

    public Blob(String str, byte[] bArr) {
        Preconditions.assertNotNull(str, "contentType");
        Preconditions.assertNotNull(bArr, UXProxyConstants.FlowControl.CONTENT_KEY);
        this.contentType = str;
        this.blobLength = bArr.length;
        this.blobContent = copyBytes(bArr);
        this.blobContentStream = null;
    }

    private byte[] copyBytes(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private C4BlobKey getBlobKey(C4BlobStore c4BlobStore) throws IOException, LiteCoreException {
        byte[] bArr = this.blobContent;
        if (bArr != null) {
            return c4BlobStore.create(bArr);
        }
        if (this.blobContentStream != null) {
            return writeDatabaseFromInitStream(c4BlobStore);
        }
        throw new CouchbaseLiteError(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("BlobContentNull"));
    }

    private byte[] getContentFromDatabase() {
        Preconditions.assertNotNull(this.database, "database");
        try {
            C4BlobStore blobStore = this.database.getBlobStore();
            try {
                C4BlobKey c4BlobKeyCreate = C4BlobKey.create(this.blobDigest);
                try {
                    FLSliceResult contents = blobStore.getContents(c4BlobKeyCreate);
                    try {
                        byte[] content = contents.getContent();
                        contents.close();
                        if (c4BlobKeyCreate != null) {
                            c4BlobKeyCreate.close();
                        }
                        blobStore.close();
                        if (content != null && content.length < MAX_CACHED_CONTENT_LENGTH) {
                            this.blobContent = content;
                        }
                        return content;
                    } catch (Throwable th) {
                        if (contents != null) {
                            try {
                                contents.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (c4BlobKeyCreate != null) {
                        try {
                            c4BlobKeyCreate.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                if (blobStore != null) {
                    try {
                        blobStore.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        } catch (LiteCoreException e) {
            String str = "Failed to read content from database for digest: " + this.blobDigest;
            com.couchbase.lite.internal.logging.Log.e(DOMAIN, str, e);
            throw new CouchbaseLiteError(str, e);
        }
    }

    private InputStream getStreamFromDatabase(BaseDatabase baseDatabase) {
        try {
            return new BlobInputStream(C4BlobKey.create(this.blobDigest), baseDatabase.getBlobStore());
        } catch (LiteCoreException | IllegalArgumentException e) {
            throw new CouchbaseLiteError("Failed opening blobContent stream.", e);
        }
    }

    private void initStream(InputStream inputStream) {
        Preconditions.assertNotNull(inputStream, "input stream");
        this.blobLength = 0L;
        this.blobContent = null;
        this.blobContentStream = inputStream;
    }

    public static boolean isBlob(Map<String, ?> map) {
        int i;
        if (map == null || !(map.get(PROP_DIGEST) instanceof String) || !TYPE_BLOB.equals(map.get(META_PROP_TYPE))) {
            return false;
        }
        if (!map.containsKey(PROP_CONTENT_TYPE)) {
            i = 2;
        } else {
            if (!(map.get(PROP_CONTENT_TYPE) instanceof String)) {
                return false;
            }
            i = 3;
        }
        Object obj = map.get(PROP_LENGTH);
        if (obj != null) {
            if (!(obj instanceof Integer) && !(obj instanceof Long)) {
                return false;
            }
            i++;
        }
        return i == map.size();
    }

    @SuppressFBWarnings({"DE_MIGHT_IGNORE"})
    private void readContentFromInitStream() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                InputStream inputStream = (InputStream) Preconditions.assertNotNull(this.blobContentStream, "content stream");
                try {
                    byte[] bArr = new byte[MAX_CACHED_CONTENT_LENGTH];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i < 0) {
                            inputStream.close();
                            this.blobContentStream = null;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            this.blobContent = byteArray;
                            this.blobLength = byteArray.length;
                            return;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                throw new CouchbaseLiteError("Failed reading blob content stream", e);
            }
        } catch (Throwable th3) {
            this.blobContentStream = null;
            throw th3;
        }
    }

    @SuppressFBWarnings({"DE_MIGHT_IGNORE"})
    private C4BlobKey writeDatabaseFromInitStream(C4BlobStore c4BlobStore) throws IOException, LiteCoreException {
        if (this.blobContentStream == null) {
            throw new CouchbaseLiteError("Blob stream is null");
        }
        try {
            C4BlobWriteStream c4BlobWriteStreamOpenWriteStream = c4BlobStore.openWriteStream();
            try {
                byte[] bArr = new byte[MAX_CACHED_CONTENT_LENGTH];
                int i = 0;
                while (true) {
                    int i2 = this.blobContentStream.read(bArr);
                    if (i2 < 0) {
                        break;
                    }
                    c4BlobWriteStreamOpenWriteStream.write(bArr, i2);
                    i += i2;
                    try {
                        this.blobContentStream.close();
                    } catch (IOException unused) {
                    }
                    this.blobContentStream = null;
                    throw th;
                }
                c4BlobWriteStreamOpenWriteStream.install();
                C4BlobKey c4BlobKeyComputeBlobKey = c4BlobWriteStreamOpenWriteStream.computeBlobKey();
                c4BlobWriteStreamOpenWriteStream.close();
                try {
                    this.blobContentStream.close();
                } catch (IOException unused2) {
                }
                this.blobContentStream = null;
                this.blobLength = i;
                byte[] bArr2 = this.blobContent;
                if (bArr2 != null && bArr2.length <= MAX_CACHED_CONTENT_LENGTH) {
                    this.blobContent = bArr;
                }
                return c4BlobKeyComputeBlobKey;
            } catch (Throwable th) {
                if (c4BlobWriteStreamOpenWriteStream != null) {
                    try {
                        c4BlobWriteStreamOpenWriteStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.blobContentStream.close();
            this.blobContentStream = null;
            throw th3;
        }
    }

    public String digest() {
        return this.blobDigest;
    }

    @Override // com.couchbase.lite.internal.fleece.FLEncodable
    public void encodeTo(FLEncoder fLEncoder) {
        boolean z = fLEncoder.getArg(ENCODER_ARG_QUERY_PARAM) != null;
        if (!z) {
            installInDatabase(fLEncoder.getArg(ENCODER_ARG_DB));
        }
        fLEncoder.beginDict(4L);
        fLEncoder.writeKey(META_PROP_TYPE);
        fLEncoder.writeValue(TYPE_BLOB);
        fLEncoder.writeKey(PROP_LENGTH);
        fLEncoder.writeValue(Long.valueOf(this.blobLength));
        fLEncoder.writeKey(PROP_CONTENT_TYPE);
        fLEncoder.writeValue(this.contentType);
        if (this.blobDigest != null) {
            fLEncoder.writeKey(PROP_DIGEST);
            fLEncoder.writeValue(this.blobDigest);
        }
        if (z) {
            fLEncoder.writeKey("data");
            fLEncoder.writeValue(getContent());
        }
        fLEncoder.endDict();
    }

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Blob)) {
            return false;
        }
        Blob blob = (Blob) obj;
        String str2 = this.blobDigest;
        return (str2 == null || (str = blob.blobDigest) == null) ? Arrays.equals(getContent(), blob.getContent()) : str2.equals(str);
    }

    protected void finalize() throws Throwable {
        try {
            InputStream inputStream = this.blobContentStream;
            if (inputStream == null) {
                return;
            }
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        } finally {
            super.finalize();
        }
    }

    public byte[] getContent() {
        if (this.blobContentStream != null) {
            readContentFromInitStream();
        }
        byte[] bArr = this.blobContent;
        if (bArr != null) {
            return copyBytes(bArr);
        }
        if (this.database != null) {
            return getContentFromDatabase();
        }
        if (this.blobDigest != null) {
            return null;
        }
        com.couchbase.lite.internal.logging.Log.w(LogDomain.DATABASE, "Blob has no digest");
        return null;
    }

    public InputStream getContentStream() {
        if (this.blobContentStream != null) {
            return null;
        }
        if (this.blobContent != null) {
            return new ByteArrayInputStream(this.blobContent);
        }
        BaseDatabase baseDatabase = this.database;
        if (baseDatabase != null) {
            return getStreamFromDatabase(baseDatabase);
        }
        if (this.blobDigest == null) {
            com.couchbase.lite.internal.logging.Log.w(LogDomain.DATABASE, "Blob has no digest");
        }
        return null;
    }

    public String getContentType() {
        return this.contentType;
    }

    public Map<String, Object> getProperties() {
        HashMap map = new HashMap();
        map.put(PROP_DIGEST, this.blobDigest);
        map.put(PROP_LENGTH, Long.valueOf(this.blobLength));
        map.put(PROP_CONTENT_TYPE, this.contentType);
        return map;
    }

    public int hashCode() {
        return Arrays.hashCode(getContent());
    }

    void installInDatabase(Database database) {
        BaseDatabase baseDatabase = this.database;
        if (baseDatabase != null) {
            if (database != null && !baseDatabase.equals(database)) {
                throw new CouchbaseLiteError(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("BlobDifferentDatabase"));
            }
            if (this.blobDigest == null) {
                throw new CouchbaseLiteError("Blob has no digest");
            }
            return;
        }
        this.database = database;
        if (this.blobDigest != null) {
            return;
        }
        try {
            C4BlobStore blobStore = database.getBlobStore();
            try {
                C4BlobKey blobKey = getBlobKey(blobStore);
                try {
                    this.blobDigest = blobKey.toString();
                    blobKey.close();
                    if (blobStore != null) {
                        blobStore.close();
                    }
                } catch (Throwable th) {
                    if (blobKey != null) {
                        try {
                            blobKey.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (blobStore != null) {
                    try {
                        blobStore.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Exception e) {
            this.database = null;
            this.blobDigest = null;
            throw new CouchbaseLiteError("Failed reading blob content from database", e);
        }
    }

    public long length() {
        return this.blobLength;
    }

    public String toJSON() {
        if (this.blobDigest == null) {
            throw new CouchbaseLiteError("A Blob may be encoded as JSON only after it has been saved in a database");
        }
        HashMap map = new HashMap();
        map.put(META_PROP_TYPE, TYPE_BLOB);
        map.put(PROP_DIGEST, this.blobDigest);
        map.put(PROP_LENGTH, Long.valueOf(this.blobLength));
        map.put(PROP_CONTENT_TYPE, this.contentType);
        try {
            JSONObject json = JSONUtils.toJSON((Map<?, ?>) map);
            return json == null ? json.toString() : JSONObjectInstrumentation.toString(json);
        } catch (JSONException e) {
            throw new CouchbaseLiteError("Could not parse Blob JSON", e);
        }
    }

    public String toString() {
        return "Blob{" + ClassUtils.objId(this) + ": " + this.blobDigest + "(" + this.contentType + ", " + length() + ")}";
    }

    long updateSize() {
        BaseDatabase baseDatabase = this.database;
        if (baseDatabase == null) {
            return -1L;
        }
        try {
            C4BlobStore blobStore = baseDatabase.getBlobStore();
            try {
                C4BlobKey c4BlobKeyCreate = C4BlobKey.create(this.blobDigest);
                try {
                    long size = blobStore.getSize(c4BlobKeyCreate);
                    if (size >= 0) {
                        this.blobLength = size;
                    }
                    if (c4BlobKeyCreate != null) {
                        c4BlobKeyCreate.close();
                    }
                    blobStore.close();
                    return size;
                } catch (Throwable th) {
                    if (c4BlobKeyCreate != null) {
                        try {
                            c4BlobKeyCreate.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (blobStore != null) {
                    try {
                        blobStore.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (LiteCoreException unused) {
            return -1L;
        }
    }

    static final class BlobInputStream extends InputStream {
        private C4BlobReadStream blobStream;
        private final byte[] buf = new byte[1];
        private C4BlobKey key;
        private C4BlobStore store;

        BlobInputStream(C4BlobKey c4BlobKey, C4BlobStore c4BlobStore) throws LiteCoreException {
            this.key = (C4BlobKey) Preconditions.assertNotNull(c4BlobKey, "key");
            this.store = (C4BlobStore) Preconditions.assertNotNull(c4BlobStore, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_STORE);
            this.blobStream = c4BlobStore.openReadStream(c4BlobKey);
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return super.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            C4BlobReadStream c4BlobReadStream = this.blobStream;
            if (c4BlobReadStream != null) {
                c4BlobReadStream.close();
                this.blobStream = null;
            }
            C4BlobKey c4BlobKey = this.key;
            if (c4BlobKey != null) {
                c4BlobKey.close();
                this.key = null;
            }
            C4BlobStore c4BlobStore = this.store;
            if (c4BlobStore != null) {
                c4BlobStore.close();
                this.store = null;
            }
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            throw new UnsupportedOperationException("'mark()' not supported for Blob stream");
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.key == null) {
                throw new IOException("Stream is closed");
            }
            byte[] bArr = this.buf;
            if (read(bArr, 0, bArr.length) <= 0) {
                return -1;
            }
            byte[] bArr2 = this.buf;
            int i = bArr2[0] & 255;
            bArr2[0] = 0;
            return i;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            throw new UnsupportedOperationException("'reset()' not supported for Blob stream");
        }

        @Override // java.io.InputStream
        public long skip(long j) throws IOException {
            if (this.key == null) {
                throw new IOException("Stream is closed");
            }
            try {
                this.blobStream.seek(j);
                return j;
            } catch (LiteCoreException e) {
                throw new IOException(e);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) throws IOException {
            return read(bArr, 0, bArr.length);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            Preconditions.assertNotNull(bArr, "buffer");
            if (i < 0) {
                throw new IndexOutOfBoundsException("Read offset < 0: " + i);
            }
            if (i2 >= 0) {
                if (i + i2 > bArr.length) {
                    throw new IndexOutOfBoundsException("off + len > buf.length (" + i + ", " + i2 + ", " + bArr.length + ")");
                }
                if (i2 == 0) {
                    return 0;
                }
                if (this.key != null) {
                    try {
                        int i3 = this.blobStream.read(bArr, i, i2);
                        if (i3 <= 0) {
                            return -1;
                        }
                        return i3;
                    } catch (LiteCoreException e) {
                        throw new IOException("Failed reading blob", e);
                    }
                }
                throw new IOException("Stream is closed");
            }
            throw new IndexOutOfBoundsException("Read length < 0: " + i2);
        }
    }

    public Blob(String str, InputStream inputStream) {
        Preconditions.assertNotNull(str, "contentType");
        this.contentType = str;
        initStream(inputStream);
    }

    public Blob(String str, URL url) throws IOException {
        Preconditions.assertNotNull(str, "contentType");
        Preconditions.assertNotNull(url, "fileUrl");
        if ("file".equalsIgnoreCase(url.getProtocol())) {
            this.contentType = str;
            initStream(url.openStream());
            return;
        }
        throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.formatStandardMessage("NotFileBasedURL", url));
    }

    private void installInDatabase(Object obj) {
        if (this.database == null && !(obj instanceof Database)) {
            throw new CouchbaseLiteError("No database for Blob save");
        }
        installInDatabase((Database) obj);
    }

    Blob(BaseDatabase baseDatabase, Map<String, Object> map) {
        this.database = baseDatabase;
        this.blobDigest = (String) map.get(PROP_DIGEST);
        Object obj = map.get(PROP_LENGTH);
        if (obj instanceof Number) {
            this.blobLength = ((Number) obj).longValue();
        } else {
            com.couchbase.lite.internal.logging.Log.w(LogDomain.DATABASE, "Blob length unspecified for blob %s: using 0.", this.blobDigest);
        }
        String str = (String) map.get(PROP_CONTENT_TYPE);
        if (str == null) {
            com.couchbase.lite.internal.logging.Log.w(LogDomain.DATABASE, "Blob type unspecified for blob %s: using '%s'", this.blobDigest, MIME_UNKNOWN);
            str = MIME_UNKNOWN;
        }
        this.contentType = str;
        Object obj2 = map.get("data");
        if (obj2 instanceof byte[]) {
            this.blobContent = (byte[]) obj2;
        }
        if (this.blobDigest == null && this.blobContent == null) {
            com.couchbase.lite.internal.logging.Log.w(DOMAIN, "Blob read from database has neither digest nor data.");
        }
    }
}
