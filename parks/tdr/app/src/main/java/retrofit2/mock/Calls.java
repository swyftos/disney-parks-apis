package retrofit2.mock;

import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import p050qb.B;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class Calls {

    static final class DeferredCall<T> implements Call<T> {
        private final Callable<Call<T>> callable;
        private Call<T> delegate;

        DeferredCall(Callable<Call<T>> callable) {
            this.callable = callable;
        }

        private synchronized Call<T> getDelegate() {
            Call<T> callFailure;
            callFailure = this.delegate;
            if (callFailure == null) {
                try {
                    callFailure = this.callable.call();
                } catch (Exception e) {
                    callFailure = Calls.failure(e);
                }
                this.delegate = callFailure;
            }
            return callFailure;
        }

        @Override // retrofit2.Call
        public void cancel() {
            getDelegate().cancel();
        }

        @Override // retrofit2.Call
        public void enqueue(Callback<T> callback) {
            getDelegate().enqueue(callback);
        }

        @Override // retrofit2.Call
        public Response<T> execute() throws IOException {
            return getDelegate().execute();
        }

        @Override // retrofit2.Call
        public boolean isCanceled() {
            return getDelegate().isCanceled();
        }

        @Override // retrofit2.Call
        public boolean isExecuted() {
            return getDelegate().isExecuted();
        }

        @Override // retrofit2.Call
        public B request() {
            return getDelegate().request();
        }

        @Override // retrofit2.Call
        public Eb.B timeout() {
            return getDelegate().timeout();
        }

        @Override // retrofit2.Call
        public Call<T> clone() {
            return new DeferredCall(this.callable);
        }
    }

    static final class FakeCall<T> implements Call<T> {
        private final Throwable error;
        private final Response<T> response;
        private final AtomicBoolean canceled = new AtomicBoolean();
        private final AtomicBoolean executed = new AtomicBoolean();

        FakeCall(Response<T> response, Throwable th) {
            if ((response == null) == (th == null)) {
                throw new AssertionError("Only one of response or error can be set.");
            }
            this.response = response;
            this.error = th;
        }

        @Override // retrofit2.Call
        public void cancel() {
            this.canceled.set(true);
        }

        @Override // retrofit2.Call
        public void enqueue(Callback<T> callback) {
            if (callback == null) {
                throw new NullPointerException("callback == null");
            }
            if (!this.executed.compareAndSet(false, true)) {
                throw new IllegalStateException("Already executed");
            }
            if (this.canceled.get()) {
                callback.onFailure(this, new IOException("canceled"));
                return;
            }
            Response<T> response = this.response;
            if (response != null) {
                callback.onResponse(this, response);
            } else {
                callback.onFailure(this, this.error);
            }
        }

        @Override // retrofit2.Call
        public Response<T> execute() throws IOException {
            if (!this.executed.compareAndSet(false, true)) {
                throw new IllegalStateException("Already executed");
            }
            if (this.canceled.get()) {
                throw new IOException("canceled");
            }
            Response<T> response = this.response;
            if (response != null) {
                return response;
            }
            throw ((Error) sneakyThrow(this.error));
        }

        @Override // retrofit2.Call
        public boolean isCanceled() {
            return this.canceled.get();
        }

        @Override // retrofit2.Call
        public boolean isExecuted() {
            return this.executed.get();
        }

        @Override // retrofit2.Call
        public B request() {
            Response<T> response = this.response;
            return response != null ? response.raw().getRequest() : new B.a().o("http://localhost").b();
        }

        @Override // retrofit2.Call
        public Eb.B timeout() {
            return Eb.B.e;
        }

        @Override // retrofit2.Call
        public Call<T> clone() {
            return new FakeCall(this.response, this.error);
        }

        /* JADX WARN: Incorrect return type in method signature: <T:Ljava/lang/Throwable;>(Ljava/lang/Throwable;)TT;^TT; */
        private static Throwable sneakyThrow(Throwable th) throws Throwable {
            throw th;
        }
    }

    private Calls() {
        throw new AssertionError("No instances.");
    }

    public static <T> Call<T> defer(Callable<Call<T>> callable) {
        return new DeferredCall(callable);
    }

    public static <T> Call<T> failure(IOException iOException) {
        return new FakeCall(null, iOException);
    }

    public static <T> Call<T> response(T t) {
        return new FakeCall(Response.success(t), null);
    }

    public static <T> Call<T> failure(Throwable th) {
        return new FakeCall(null, th);
    }

    public static <T> Call<T> response(Response<T> response) {
        return new FakeCall(response, null);
    }
}
