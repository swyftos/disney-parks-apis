package com.coroutines;

import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JA\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/inmobile/MMEWrapperSuspendable;", MMEConstants.EMPTY, "sendDeviceData", MMEConstants.EMPTY, MMEConstants.EMPTY, "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", MMEConstants.EMPTY, "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface MMEWrapperSuspendable {

    @Metadata(k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: Ё040104010401Ё0401Ё, reason: contains not printable characters */
        public static int f2740401040104010401 = 2;

        /* JADX INFO: renamed from: Ё0401Ё0401Ё0401Ё, reason: contains not printable characters */
        public static int f275040104010401 = 0;

        /* JADX INFO: renamed from: ЁЁ04010401Ё0401Ё, reason: contains not printable characters */
        public static int f276040104010401 = 1;

        /* JADX INFO: renamed from: ЁЁЁ0401Ё0401Ё, reason: contains not printable characters */
        public static int f27704010401 = 50;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object sendDeviceData$default(MMEWrapperSuspendable mMEWrapperSuspendable, String str, Map map, Continuation continuation, int i, Object obj) {
            int i2 = f27704010401;
            if (((f276040104010401 + i2) * i2) % f2740401040104010401 != f275040104010401) {
                f27704010401 = m36104010401();
                f275040104010401 = 49;
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendDeviceData");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            int i3 = i & 2;
            int i4 = f27704010401;
            if (((f276040104010401 + i4) * i4) % f2740401040104010401 != f275040104010401) {
                f27704010401 = 72;
                f275040104010401 = 70;
            }
            if (i3 != 0) {
                map = null;
            }
            return mMEWrapperSuspendable.sendDeviceData(str, map, continuation);
        }

        /* JADX INFO: renamed from: ЁЁЁЁ04010401Ё, reason: contains not printable characters */
        public static int m36104010401() {
            return 75;
        }
    }

    Object sendDeviceData(String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super Map<String, ?>> continuation);

    Object start(Continuation<? super Map<String, ?>> continuation);
}
