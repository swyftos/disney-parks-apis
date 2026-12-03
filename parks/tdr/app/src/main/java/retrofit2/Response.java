package retrofit2;

import java.util.Objects;
import p050qb.A;
import p050qb.B;
import p050qb.D;
import p050qb.E;
import p050qb.u;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class Response<T> {
    private final T body;
    private final E errorBody;
    private final D rawResponse;

    private Response(D d, T t, E e) {
        this.rawResponse = d;
        this.body = t;
        this.errorBody = e;
    }

    public static <T> Response<T> error(int i, E e) {
        Objects.requireNonNull(e, "body == null");
        if (i >= 400) {
            return error(e, new D.a().b(new OkHttpCall.NoContentResponseBody(e.getA(), e.getB())).g(i).n("Response.error()").q(A.HTTP_1_1).s(new B.a().o("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 400: " + i);
    }

    public static <T> Response<T> success(T t) {
        return success(t, new D.a().g(200).n("OK").q(A.HTTP_1_1).s(new B.a().o("http://localhost/").b()).c());
    }

    public T body() {
        return this.body;
    }

    public int code() {
        return this.rawResponse.getCode();
    }

    public E errorBody() {
        return this.errorBody;
    }

    public u headers() {
        return this.rawResponse.getHeaders();
    }

    public boolean isSuccessful() {
        return this.rawResponse.W();
    }

    public String message() {
        return this.rawResponse.getMessage();
    }

    public D raw() {
        return this.rawResponse;
    }

    public String toString() {
        return this.rawResponse.toString();
    }

    public static <T> Response<T> success(int i, T t) {
        if (i >= 200 && i < 300) {
            return success(t, new D.a().g(i).n("Response.success()").q(A.HTTP_1_1).s(new B.a().o("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i);
    }

    public static <T> Response<T> error(E e, D d) {
        Objects.requireNonNull(e, "body == null");
        Objects.requireNonNull(d, "rawResponse == null");
        if (!d.W()) {
            return new Response<>(d, null, e);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> Response<T> success(T t, u uVar) {
        Objects.requireNonNull(uVar, "headers == null");
        return success(t, new D.a().g(200).n("OK").q(A.HTTP_1_1).l(uVar).s(new B.a().o("http://localhost/").b()).c());
    }

    public static <T> Response<T> success(T t, D d) {
        Objects.requireNonNull(d, "rawResponse == null");
        if (d.W()) {
            return new Response<>(d, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }
}
