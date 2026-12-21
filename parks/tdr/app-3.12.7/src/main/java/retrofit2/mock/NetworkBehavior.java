package retrofit2.mock;

import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p221qb.E;
import p221qb.x;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class NetworkBehavior {
    private static final int DEFAULT_DELAY_MS = 2000;
    private static final int DEFAULT_ERROR_PERCENT = 0;
    private static final int DEFAULT_FAILURE_PERCENT = 3;
    private static final int DEFAULT_VARIANCE_PERCENT = 40;
    private final Random random;
    private volatile long delayMs = 2000;
    private volatile int variancePercent = DEFAULT_VARIANCE_PERCENT;
    private volatile int failurePercent = 3;
    private volatile int errorPercent = 0;
    private volatile Callable<Response<?>> errorFactory = new Callable() { // from class: retrofit2.mock.b
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return Response.error(500, E.create((x) null, new byte[0]));
        }
    };
    private volatile Throwable failureException = new MockRetrofitIOException();

    private NetworkBehavior(Random random) {
        this.random = random;
        this.failureException.setStackTrace(new StackTraceElement[0]);
    }

    private static void checkPercentageValidity(int i10, String str) {
        if (i10 < 0 || i10 > 100) {
            throw new IllegalArgumentException(str);
        }
    }

    public static NetworkBehavior create() {
        return new NetworkBehavior(new Random());
    }

    public long calculateDelay(TimeUnit timeUnit) {
        float f10 = this.variancePercent / 100.0f;
        float f11 = 1.0f - f10;
        return TimeUnit.MILLISECONDS.convert((long) (this.delayMs * (f11 + (this.random.nextFloat() * ((f10 + 1.0f) - f11)))), timeUnit);
    }

    public boolean calculateIsError() {
        return this.random.nextInt(100) < this.errorPercent;
    }

    public boolean calculateIsFailure() {
        return this.random.nextInt(100) < this.failurePercent;
    }

    public Response<?> createErrorResponse() {
        try {
            Response<?> responseCall = this.errorFactory.call();
            if (responseCall == null) {
                throw new IllegalStateException("Error factory returned null.");
            }
            if (responseCall.isSuccessful()) {
                throw new IllegalStateException("Error factory returned successful response.");
            }
            return responseCall;
        } catch (Exception e10) {
            throw new IllegalStateException("Error factory threw an exception.", e10);
        }
    }

    public long delay(TimeUnit timeUnit) {
        return TimeUnit.MILLISECONDS.convert(this.delayMs, timeUnit);
    }

    public int errorPercent() {
        return this.errorPercent;
    }

    public Throwable failureException() {
        return this.failureException;
    }

    public int failurePercent() {
        return this.failurePercent;
    }

    public void setDelay(long j10, TimeUnit timeUnit) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Amount must be positive value.");
        }
        this.delayMs = timeUnit.toMillis(j10);
    }

    public void setErrorFactory(Callable<Response<?>> callable) {
        if (callable == null) {
            throw new NullPointerException("errorFactory == null");
        }
        this.errorFactory = callable;
    }

    public void setErrorPercent(int i10) {
        checkPercentageValidity(i10, "Error percentage must be between 0 and 100.");
        this.errorPercent = i10;
    }

    public void setFailureException(Throwable th) {
        if (th == null) {
            throw new NullPointerException("exception == null");
        }
        this.failureException = th;
    }

    public void setFailurePercent(int i10) {
        checkPercentageValidity(i10, "Failure percentage must be between 0 and 100.");
        this.failurePercent = i10;
    }

    public void setVariancePercent(int i10) {
        checkPercentageValidity(i10, "Variance percentage must be between 0 and 100.");
        this.variancePercent = i10;
    }

    public int variancePercent() {
        return this.variancePercent;
    }

    public static NetworkBehavior create(Random random) {
        if (random != null) {
            return new NetworkBehavior(random);
        }
        throw new NullPointerException("random == null");
    }
}
