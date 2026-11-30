package s9;

import i50.c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Li50/c;", "Lc40/a$a;", "a", "(Li50/c;)Lc40/a$a;", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class f {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.NO_PARK_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.NO_TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.LOAD_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.INVALID_PARK_ADMISSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.INVALID_PARK_PASS_TIME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.INVALID_PARK_TICKET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c.NO_VALID_ENTITLEMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[c.STACKED_ENTITLEMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[c.NON_MODIFIABLE_ENTITLEMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final c40.a.EnumC0003a a(c cVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        switch (a.$EnumSwitchMapping$0[cVar.ordinal()]) {
            case 1:
                return c40.a.EnumC0003a.NO_PARK_PASS;
            case 2:
                return c40.a.EnumC0003a.NO_TICKET;
            case 3:
                return c40.a.EnumC0003a.LOAD_ERROR;
            case 4:
                return c40.a.EnumC0003a.INVALID_PARK_ADMISSION;
            case 5:
                return c40.a.EnumC0003a.INVALID_PARK_PASS_TIME;
            case 6:
                return c40.a.EnumC0003a.INVALID_PARK_TICKET;
            case 7:
                return c40.a.EnumC0003a.NO_VALID_ENTITLEMENT;
            case 8:
                return c40.a.EnumC0003a.STACKED_ENTITLEMENT;
            case 9:
                return c40.a.EnumC0003a.NON_MODIFIABLE_ENTITLEMENT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
