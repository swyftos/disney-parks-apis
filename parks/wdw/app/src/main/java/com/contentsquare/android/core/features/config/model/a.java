package com.contentsquare.android.core.features.config.model;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/a;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "fps", ResidentOffersDataFactory.EMPTY_STRING, "densityScaleDown", "<init>", "(Ljava/lang/String;IIF)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "I", "getFps", "()I", "F", "getDensityScaleDown", "()F", "Companion", "a", "LOW", "MEDIUM", "HIGH", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum a {
    LOW(5, 2.0f),
    MEDIUM(10, 1.5f),
    HIGH(10, 1.0f);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DEFAULT_RECORDING_QUALITY;
    private final float densityScaleDown;

    /* JADX INFO: renamed from: fps, reason: from kotlin metadata and from toString */
    private final int FPS;

    /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/a$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "name", "Lcom/contentsquare/android/core/features/config/model/a;", "b", "(Ljava/lang/String;)Lcom/contentsquare/android/core/features/config/model/a;", "DEFAULT_RECORDING_QUALITY", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return a.DEFAULT_RECORDING_QUALITY;
        }

        @NotNull
        public final a b(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            String upperCase = name.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return a.valueOf(upperCase);
        }

        private Companion() {
        }
    }

    static {
        String lowerCase = "MEDIUM".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        DEFAULT_RECORDING_QUALITY = lowerCase;
    }

    a(int i, float f) {
        this.FPS = i;
        this.densityScaleDown = f;
    }

    public final float getDensityScaleDown() {
        return this.densityScaleDown;
    }

    /* JADX INFO: renamed from: getFps, reason: from getter */
    public final int getFPS() {
        return this.FPS;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return name() + " (FPS=" + this.FPS + " ImageQuality=" + this.densityScaleDown + '(' + ordinal() + "))";
    }
}
