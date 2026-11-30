package com.disney.hkdlar.utils;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.hkdlar.helper.HKDLARDeepLinkCallback;
import com.disney.hkdlcore.couchbase.HKDLConfigInfo;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoHelper;
import com.disney.hkdlcore.couchbase.Navigation;
import com.disney.hkdlcore.di.managers.HKDLCoreManager;
import dp.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLARUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARUtils$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getDeepLinkIntent", C4Constants.LogDomain.DEFAULT, "coreManager", "Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", "subfeature", C4Constants.LogDomain.DEFAULT, CommerceConstants.DEEPLINK_PARAM_POI, "name", "callback", "Lcom/disney/hkdlar/helper/HKDLARDeepLinkCallback;", "covertToBaiduCords", C4Constants.LogDomain.DEFAULT, "latitude", C4Constants.LogDomain.DEFAULT, "longitude", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void getDeepLinkIntent$lambda$0(Ref.ObjectRef objectRef, String str, String str2, String str3, HKDLARDeepLinkCallback hKDLARDeepLinkCallback, HKDLCoreManager hKDLCoreManager, g gVar) {
            try {
                Object obj = gVar.get(0);
                Intrinsics.checkNotNull(obj);
                HKDLConfigInfoHelper hKDLConfigInfoHelper = new HKDLConfigInfoHelper((HKDLConfigInfo) obj);
                if (((dp.a) objectRef.element) != null) {
                    hKDLCoreManager.getConfigInfoRepository().getHkdlConfig().y((dp.a) objectRef.element);
                }
                if (str3.length() > 0) {
                    str = str + ".poi";
                    str2 = str3;
                } else if (str2.length() > 0) {
                    str = str + ".name";
                }
                Navigation hkdlConfigNavigation = hKDLConfigInfoHelper.getHkdlConfigNavigation("hkdlar", str, str2);
                if (hkdlConfigNavigation != null) {
                    hkdlConfigNavigation.getValue();
                }
                String value = hkdlConfigNavigation != null ? hkdlConfigNavigation.getValue() : null;
                if (value != null) {
                    switch (value.hashCode()) {
                        case -1266085216:
                            if (value.equals("frozen")) {
                                hKDLARDeepLinkCallback.onSuccess("world_of_frozen_v2");
                                return;
                            }
                            break;
                        case -94061704:
                            if (value.equals("frozen1stAnniversaryWithCollectible")) {
                                hKDLARDeepLinkCallback.onSuccess("frozen1stAnniversaryWithCollectible");
                                return;
                            }
                            break;
                        case 95938952:
                            if (value.equals("duffy")) {
                                hKDLARDeepLinkCallback.onSuccess("duffy_and_friends_v2");
                                return;
                            }
                            break;
                        case 642082711:
                            if (value.equals("frozenEvent1")) {
                                hKDLARDeepLinkCallback.onSuccess("frozenEvent1");
                                return;
                            }
                            break;
                        case 642082712:
                            if (value.equals("frozenEvent2")) {
                                hKDLARDeepLinkCallback.onSuccess("frozenEvent2");
                                return;
                            }
                            break;
                        case 797607038:
                            if (value.equals("frozen1stAnniversary")) {
                                hKDLARDeepLinkCallback.onSuccess("frozen1stAnniversary");
                                return;
                            }
                            break;
                        case 1754083021:
                            if (value.equals("magicalHeadband")) {
                                hKDLARDeepLinkCallback.onSuccess("magicalHeadband");
                                return;
                            }
                            break;
                        case 1869954435:
                            if (value.equals("kaiTakEvent2")) {
                                hKDLARDeepLinkCallback.onSuccess("kaiTakEvent2");
                                return;
                            }
                            break;
                        case 1999983759:
                            if (value.equals("kaiTakEvent")) {
                                hKDLARDeepLinkCallback.onSuccess("kaiTakEvent");
                                return;
                            }
                            break;
                    }
                }
                hKDLARDeepLinkCallback.onFailure("No AR World");
            } catch (Exception e) {
                hKDLARDeepLinkCallback.onFailure(String.valueOf(e.getMessage()));
            }
        }

        public final double[] covertToBaiduCords(double latitude, double longitude) {
            double[] dArrB = ks.a.b(latitude, longitude);
            Intrinsics.checkNotNullExpressionValue(dArrB, "convertWGSToBD(...)");
            return dArrB;
        }

        public final void getDeepLinkIntent(final HKDLCoreManager coreManager, final String subfeature, final String poi, final String name, final HKDLARDeepLinkCallback callback) {
            Intrinsics.checkNotNullParameter(coreManager, "coreManager");
            Intrinsics.checkNotNullParameter(subfeature, "subfeature");
            Intrinsics.checkNotNullParameter(poi, CommerceConstants.DEEPLINK_PARAM_POI);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(callback, "callback");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new dp.a() { // from class: com.disney.hkdlar.utils.a
                public final void a(Object obj) {
                    HKDLARUtils.Companion.getDeepLinkIntent$lambda$0(objectRef, subfeature, name, poi, callback, coreManager, (g) obj);
                }
            };
            coreManager.getConfigInfoRepository().getHkdlConfig().V((dp.a) objectRef.element);
        }

        private Companion() {
        }
    }
}
