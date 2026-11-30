package fd;

import apptentive.com.android.feedback.ratingdialog.RatingDialogViewModel;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0080\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lfd/d;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "a", "BASIC", "CAROUSEL", "INPUT_BOX", "ZERO_BEZEL", "PRODUCT_RATING", "PRODUCT_CATALOG", "MULTI_ICON", "TIMER", "UNKNOWN", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum d {
    BASIC("basic"),
    CAROUSEL("car"),
    INPUT_BOX("input"),
    ZERO_BEZEL("zb"),
    PRODUCT_RATING(RatingDialogViewModel.CODE_POINT_RATE),
    PRODUCT_CATALOG("cat"),
    MULTI_ICON("icon"),
    TIMER("timer"),
    UNKNOWN("unknown");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String value;

    /* JADX INFO: renamed from: fd.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lfd/d$a;", "", "<init>", "()V", "", "value", "Lfd/d;", "a", "(Ljava/lang/String;)Lfd/d;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        @NotNull
        public final d a(@Nullable String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case 3880:
                        if (value.equals("zb")) {
                            return d.ZERO_BEZEL;
                        }
                        break;
                    case 98260:
                        if (value.equals("car")) {
                            return d.CAROUSEL;
                        }
                        break;
                    case 98262:
                        if (value.equals("cat")) {
                            return d.PRODUCT_CATALOG;
                        }
                        break;
                    case 3226745:
                        if (value.equals("icon")) {
                            return d.MULTI_ICON;
                        }
                        break;
                    case 3493088:
                        if (value.equals(RatingDialogViewModel.CODE_POINT_RATE)) {
                            return d.PRODUCT_RATING;
                        }
                        break;
                    case 93508654:
                        if (value.equals("basic")) {
                            return d.BASIC;
                        }
                        break;
                    case 100358090:
                        if (value.equals("input")) {
                            return d.INPUT_BOX;
                        }
                        break;
                    case 110364485:
                        if (value.equals("timer")) {
                            return d.TIMER;
                        }
                        break;
                }
            }
            return d.UNKNOWN;
        }

        private Companion() {
        }
    }

    d(String str) {
        this.value = str;
    }

    @JvmStatic
    @NotNull
    public static final d fromString(@Nullable String str) {
        return INSTANCE.a(str);
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
