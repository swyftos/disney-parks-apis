package retrofit2;

import java.util.Objects;
import p221qb.A;
import p221qb.B;
import p221qb.D;
import p221qb.E;
import p221qb.u;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class Response<T> {
    private final T body;
    private final E errorBody;
    private final D rawResponse;

    private Response(D d10, T t10, E e10) {
        this.rawResponse = d10;
        this.body = t10;
        this.errorBody = e10;
    }

    public static <T> Response<T> error(int i10, E e10) {
        Objects.requireNonNull(e10, "body == null");
        if (i10 >= 400) {
            return error(e10, new D.a().b(new OkHttpCall.NoContentResponseBody(e10.getF50543a(), e10.getF50544b())).g(i10).m("Response.error()").p(A.HTTP_1_1).r(new B.a().h("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 400: " + i10);
    }

    public static <T> Response<T> success(T t10) {
        return success(t10, new D.a().g(200).m("OK").p(A.HTTP_1_1).r(new B.a().h("http://localhost/").b()).c());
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
        return this.rawResponse.Z();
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

    public static <T> Response<T> success(int i10, T t10) {
        if (i10 >= 200 && i10 < 300) {
            return success(t10, new D.a().g(i10).m("Response.success()").p(A.HTTP_1_1).r(new B.a().h("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i10);
    }

    public static <T> Response<T> error(E e10, D d10) {
        Objects.requireNonNull(e10, "body == null");
        Objects.requireNonNull(d10, "rawResponse == null");
        if (!d10.Z()) {
            return new Response<>(d10, null, e10);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> Response<T> success(T t10, u uVar) {
        Objects.requireNonNull(uVar, "headers == null");
        return success(t10, new D.a().g(200).m("OK").p(A.HTTP_1_1).k(uVar).r(new B.a().h("http://localhost/").b()).c());
    }

    public static <T> Response<T> success(T t10, D d10) {
        Objects.requireNonNull(d10, "rawResponse == null");
        if (d10.Z()) {
            return new Response<>(d10, t10, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }
}
