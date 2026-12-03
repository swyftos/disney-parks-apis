package retrofit2;

import Eb.C0325d;
import Eb.f;
import Eb.i;
import Eb.n;
import java.io.IOException;
import java.util.Objects;
import p050qb.B;
import p050qb.D;
import p050qb.E;
import p050qb.InterfaceC1569e;
import p050qb.InterfaceC1570f;
import p050qb.x;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
final class OkHttpCall<T> implements Call<T> {
    private final Object[] args;
    private final InterfaceC1569e.a callFactory;
    private volatile boolean canceled;
    private Throwable creationFailure;
    private boolean executed;
    private InterfaceC1569e rawCall;
    private final RequestFactory requestFactory;
    private final Converter<E, T> responseConverter;

    static final class ExceptionCatchingResponseBody extends E {
        private final E delegate;
        private final f delegateSource;
        IOException thrownException;

        ExceptionCatchingResponseBody(E e) {
            this.delegate = e;
            this.delegateSource = n.b(new i(e.getSource()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // Eb.i, Eb.A
                public long read(C0325d c0325d, long j) throws IOException {
                    try {
                        return super.read(c0325d, j);
                    } catch (IOException e2) {
                        ExceptionCatchingResponseBody.this.thrownException = e2;
                        throw e2;
                    }
                }
            });
        }

        @Override // p050qb.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        @Override // p050qb.E
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            return this.delegate.getContentLength();
        }

        @Override // p050qb.E
        /* JADX INFO: renamed from: contentType */
        public x getA() {
            return this.delegate.getA();
        }

        @Override // p050qb.E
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

        NoContentResponseBody(x xVar, long j) {
            this.contentType = xVar;
            this.contentLength = j;
        }

        @Override // p050qb.E
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            return this.contentLength;
        }

        @Override // p050qb.E
        /* JADX INFO: renamed from: contentType */
        public x getA() {
            return this.contentType;
        }

        @Override // p050qb.E
        /* JADX INFO: renamed from: source */
        public f getSource() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    OkHttpCall(RequestFactory requestFactory, Object[] objArr, InterfaceC1569e.a aVar, Converter<E, T> converter) {
        this.requestFactory = requestFactory;
        this.args = objArr;
        this.callFactory = aVar;
        this.responseConverter = converter;
    }

    private InterfaceC1569e createRawCall() throws IOException {
        InterfaceC1569e interfaceC1569eB = this.callFactory.b(this.requestFactory.create(this.args));
        if (interfaceC1569eB != null) {
            return interfaceC1569eB;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    private InterfaceC1569e getRawCall() throws IOException {
        InterfaceC1569e interfaceC1569e = this.rawCall;
        if (interfaceC1569e != null) {
            return interfaceC1569e;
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
            InterfaceC1569e interfaceC1569eCreateRawCall = createRawCall();
            this.rawCall = interfaceC1569eCreateRawCall;
            return interfaceC1569eCreateRawCall;
        } catch (IOException | Error | RuntimeException e) {
            Utils.throwIfFatal(e);
            this.creationFailure = e;
            throw e;
        }
    }

    @Override // retrofit2.Call
    public void cancel() {
        InterfaceC1569e interfaceC1569e;
        this.canceled = true;
        synchronized (this) {
            interfaceC1569e = this.rawCall;
        }
        if (interfaceC1569e != null) {
            interfaceC1569e.cancel();
        }
    }

    @Override // retrofit2.Call
    public void enqueue(final Callback<T> callback) {
        InterfaceC1569e interfaceC1569e;
        Throwable th;
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            try {
                if (this.executed) {
                    throw new IllegalStateException("Already executed.");
                }
                this.executed = true;
                interfaceC1569e = this.rawCall;
                th = this.creationFailure;
                if (interfaceC1569e == null && th == null) {
                    try {
                        InterfaceC1569e interfaceC1569eCreateRawCall = createRawCall();
                        this.rawCall = interfaceC1569eCreateRawCall;
                        interfaceC1569e = interfaceC1569eCreateRawCall;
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
            interfaceC1569e.cancel();
        }
        interfaceC1569e.E(new InterfaceC1570f() { // from class: retrofit2.OkHttpCall.1
            private void callFailure(Throwable th4) {
                try {
                    callback.onFailure(OkHttpCall.this, th4);
                } catch (Throwable th5) {
                    Utils.throwIfFatal(th5);
                    th5.printStackTrace();
                }
            }

            @Override // p050qb.InterfaceC1570f
            public void onFailure(InterfaceC1569e interfaceC1569e2, IOException iOException) {
                callFailure(iOException);
            }

            @Override // p050qb.InterfaceC1570f
            public void onResponse(InterfaceC1569e interfaceC1569e2, D d) {
                try {
                    try {
                        callback.onResponse(OkHttpCall.this, OkHttpCall.this.parseResponse(d));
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
        InterfaceC1569e rawCall;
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
        boolean z = true;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            try {
                InterfaceC1569e interfaceC1569e = this.rawCall;
                if (interfaceC1569e == null || !interfaceC1569e.getCanceled()) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // retrofit2.Call
    public synchronized boolean isExecuted() {
        return this.executed;
    }

    Response<T> parseResponse(D d) throws IOException {
        E body = d.getBody();
        D dC = d.U().b(new NoContentResponseBody(body.getA(), body.getContentLength())).c();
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
        } catch (RuntimeException e) {
            exceptionCatchingResponseBody.throwIfCaught();
            throw e;
        }
    }

    @Override // retrofit2.Call
    public synchronized B request() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return getRawCall().getOriginalRequest();
    }

    @Override // retrofit2.Call
    public synchronized Eb.B timeout() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create call.", e);
        }
        return getRawCall().timeout();
    }

    @Override // retrofit2.Call
    public OkHttpCall<T> clone() {
        return new OkHttpCall<>(this.requestFactory, this.args, this.callFactory, this.responseConverter);
    }
}
