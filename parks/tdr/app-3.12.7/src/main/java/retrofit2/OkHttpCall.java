package retrofit2;

import Eb.C0797d;
import Eb.f;
import Eb.i;
import Eb.n;
import java.io.IOException;
import java.util.Objects;
import p221qb.B;
import p221qb.D;
import p221qb.E;
import p221qb.InterfaceC4865e;
import p221qb.InterfaceC4866f;
import p221qb.x;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
final class OkHttpCall<T> implements Call<T> {
    private final Object[] args;
    private final InterfaceC4865e.a callFactory;
    private volatile boolean canceled;
    private Throwable creationFailure;
    private boolean executed;
    private InterfaceC4865e rawCall;
    private final RequestFactory requestFactory;
    private final Converter<E, T> responseConverter;

    static final class ExceptionCatchingResponseBody extends E {
        private final E delegate;
        private final f delegateSource;
        IOException thrownException;

        ExceptionCatchingResponseBody(E e10) {
            this.delegate = e10;
            this.delegateSource = n.b(new i(e10.getSource()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // Eb.i, Eb.A
                public long read(C0797d c0797d, long j10) throws IOException {
                    try {
                        return super.read(c0797d, j10);
                    } catch (IOException e11) {
                        ExceptionCatchingResponseBody.this.thrownException = e11;
                        throw e11;
                    }
                }
            });
        }

        @Override // p221qb.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        @Override // p221qb.E
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            return this.delegate.getContentLength();
        }

        @Override // p221qb.E
        /* JADX INFO: renamed from: contentType */
        public x getF50543a() {
            return this.delegate.getF50543a();
        }

        @Override // p221qb.E
        /* JADX INFO: renamed from: source */
        public f getSource() {
            return this.delegateSource;
        }

        void throwIfCaught() throws IOException {
            IOException iOException = this.thrownException;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    static final class NoContentResponseBody extends E {
        private final long contentLength;
        private final x contentType;

        NoContentResponseBody(x xVar, long j10) {
            this.contentType = xVar;
            this.contentLength = j10;
        }

        @Override // p221qb.E
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            return this.contentLength;
        }

        @Override // p221qb.E
        /* JADX INFO: renamed from: contentType */
        public x getF50543a() {
            return this.contentType;
        }

        @Override // p221qb.E
        /* JADX INFO: renamed from: source */
        public f getSource() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    OkHttpCall(RequestFactory requestFactory, Object[] objArr, InterfaceC4865e.a aVar, Converter<E, T> converter) {
        this.requestFactory = requestFactory;
        this.args = objArr;
        this.callFactory = aVar;
        this.responseConverter = converter;
    }

    private InterfaceC4865e createRawCall() throws IOException {
        InterfaceC4865e interfaceC4865eB = this.callFactory.b(this.requestFactory.create(this.args));
        if (interfaceC4865eB != null) {
            return interfaceC4865eB;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    private InterfaceC4865e getRawCall() throws IOException {
        InterfaceC4865e interfaceC4865e = this.rawCall;
        if (interfaceC4865e != null) {
            return interfaceC4865e;
        }
        Throwable th = this.creationFailure;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            InterfaceC4865e interfaceC4865eCreateRawCall = createRawCall();
            this.rawCall = interfaceC4865eCreateRawCall;
            return interfaceC4865eCreateRawCall;
        } catch (IOException | Error | RuntimeException e10) {
            Utils.throwIfFatal(e10);
            this.creationFailure = e10;
            throw e10;
        }
    }

    @Override // retrofit2.Call
    public void cancel() {
        InterfaceC4865e interfaceC4865e;
        this.canceled = true;
        synchronized (this) {
            interfaceC4865e = this.rawCall;
        }
        if (interfaceC4865e != null) {
            interfaceC4865e.cancel();
        }
    }

    @Override // retrofit2.Call
    public void enqueue(final Callback<T> callback) {
        InterfaceC4865e interfaceC4865e;
        Throwable th;
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            try {
                if (this.executed) {
                    throw new IllegalStateException("Already executed.");
                }
                this.executed = true;
                interfaceC4865e = this.rawCall;
                th = this.creationFailure;
                if (interfaceC4865e == null && th == null) {
                    try {
                        InterfaceC4865e interfaceC4865eCreateRawCall = createRawCall();
                        this.rawCall = interfaceC4865eCreateRawCall;
                        interfaceC4865e = interfaceC4865eCreateRawCall;
                    } catch (Throwable th2) {
                        th = th2;
                        Utils.throwIfFatal(th);
                        this.creationFailure = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            callback.onFailure(this, th);
            return;
        }
        if (this.canceled) {
            interfaceC4865e.cancel();
        }
        interfaceC4865e.D(new InterfaceC4866f() { // from class: retrofit2.OkHttpCall.1
            private void callFailure(Throwable th4) {
                try {
                    callback.onFailure(OkHttpCall.this, th4);
                } catch (Throwable th5) {
                    Utils.throwIfFatal(th5);
                    th5.printStackTrace();
                }
            }

            @Override // p221qb.InterfaceC4866f
            public void onFailure(InterfaceC4865e interfaceC4865e2, IOException iOException) {
                callFailure(iOException);
            }

            @Override // p221qb.InterfaceC4866f
            public void onResponse(InterfaceC4865e interfaceC4865e2, D d10) {
                try {
                    try {
                        callback.onResponse(OkHttpCall.this, OkHttpCall.this.parseResponse(d10));
                    } catch (Throwable th4) {
                        Utils.throwIfFatal(th4);
                        th4.printStackTrace();
                    }
                } catch (Throwable th5) {
                    Utils.throwIfFatal(th5);
                    callFailure(th5);
                }
            }
        });
    }

    @Override // retrofit2.Call
    public Response<T> execute() throws IOException {
        InterfaceC4865e rawCall;
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already executed.");
            }
            this.executed = true;
            rawCall = getRawCall();
        }
        if (this.canceled) {
            rawCall.cancel();
        }
        return parseResponse(rawCall.execute());
    }

    @Override // retrofit2.Call
    public boolean isCanceled() {
        boolean z10 = true;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            try {
                InterfaceC4865e interfaceC4865e = this.rawCall;
                if (interfaceC4865e == null || !interfaceC4865e.getCanceled()) {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // retrofit2.Call
    public synchronized boolean isExecuted() {
        return this.executed;
    }

    Response<T> parseResponse(D d10) throws IOException {
        E body = d10.getBody();
        D dC = d10.U().b(new NoContentResponseBody(body.getF50543a(), body.getContentLength())).c();
        int code = dC.getCode();
        if (code < 200 || code >= 300) {
            try {
                return Response.error(Utils.buffer(body), dC);
            } finally {
                body.close();
            }
        }
        if (code == 204 || code == 205) {
            body.close();
            return Response.success((Object) null, dC);
        }
        ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(body);
        try {
            return Response.success(this.responseConverter.convert(exceptionCatchingResponseBody), dC);
        } catch (RuntimeException e10) {
            exceptionCatchingResponseBody.throwIfCaught();
            throw e10;
        }
    }

    @Override // retrofit2.Call
    public synchronized B request() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return getRawCall().getOriginalRequest();
    }

    @Override // retrofit2.Call
    public synchronized Eb.B timeout() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create call.", e10);
        }
        return getRawCall().timeout();
    }

    @Override // retrofit2.Call
    public OkHttpCall<T> clone() {
        return new OkHttpCall<>(this.requestFactory, this.args, this.callFactory, this.responseConverter);
    }
}
