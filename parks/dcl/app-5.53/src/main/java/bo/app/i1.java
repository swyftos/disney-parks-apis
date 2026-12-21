package bo.app;

import android.os.SystemClock;
import com.braze.support.BrazeLogger;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class i1 implements w1 {
    public static final a g = new a(null);
    private static final int h = (int) TimeUnit.SECONDS.toMillis(45);
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final Random e;
    private int f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(Random random, int i, int i2) {
            Intrinsics.checkNotNullParameter(random, "random");
            return random.nextInt(Math.abs(i - i2) + 1) + Math.min(i, i2);
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Computing new sleep delay. Previous sleep delay: " + i1.this.f;
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i, int i2) {
            super(0);
            this.c = i;
            this.d = i2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "New sleep duration: " + i1.this.f + " ms. Default sleep duration: " + this.c + " ms. Max sleep: " + i1.this.a + " ms. Min sleep: " + i1.this.c + " ms. Scale factor: " + i1.this.d + " randomValueBetweenSleepIntervals: " + this.d;
        }
    }

    public i1(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = RandomKt.Random(SystemClock.uptimeMillis());
    }

    @Override // bo.app.w1
    public int a() {
        return a(this.b);
    }

    @Override // bo.app.w1
    public void b() {
        this.f = 0;
    }

    public boolean c() {
        return this.f != 0;
    }

    public int a(int i) {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, new b(), 3, (Object) null);
        int iA = g.a(this.e, i, this.f * this.d);
        this.f = Math.max(this.c, Math.min(this.a, iA));
        BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, new c(i, iA), 3, (Object) null);
        return this.f;
    }

    public /* synthetic */ i1(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i5 & 2) != 0 ? h : i2, (i5 & 4) != 0 ? l5.e.b() : i3, (i5 & 8) != 0 ? 3 : i4);
    }
}
