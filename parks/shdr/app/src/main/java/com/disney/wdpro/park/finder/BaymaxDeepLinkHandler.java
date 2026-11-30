package com.disney.wdpro.park.finder;

import android.net.Uri;
import android.text.TextUtils;
import com.disney.wdpro.facilityui.model.FinderMapType;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.myplanrevamp.model.MyPlanDeepLinkEvent;
import com.disney.wdpro.myplanrevamp.model.MyPlanType;
import com.disney.wdpro.myplanrevamp.model.TicketAndPassEntryType;
import com.disney.wdpro.park.BaymaxFinderDeepLinkAction;
import com.disney.wdpro.park.tangram.support.RouterUtil;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJS\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0016J \u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002JU\u0010\u001b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010\u0016¨\u0006 "}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler;", "", "<init>", "()V", "handleDeepLinking", "", "deepLinkAction", "Lcom/disney/wdpro/park/BaymaxFinderDeepLinkAction;", "deepLinkUri", "Landroid/net/Uri;", "myPlanType", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;", "ticketAndPassEntry", "Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;", "ticketAndPassVid", "", "isShowFacialPassEntry", "", "deepLinkEvent", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "myPlanDeepLinkAction", "deepLink", "(Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;Lcom/disney/wdpro/park/BaymaxFinderDeepLinkAction;Landroid/net/Uri;Ljava/lang/String;)V", "handleFinder", "mapType", "Lcom/disney/wdpro/facilityui/model/FinderMapType;", "finderDeepLinkAction", "handleMyPlan", "myPlanDeeplinkAction", "hybridUrl", "DeepLinkPath", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaymaxDeepLinkHandler {
    private static final String DUMMYTYPE_PARAMETER = "dummyType";
    private static final String FINDER_PARAMETER = "finder";
    private static final String MAIN_DEEP_LINK = "path";
    public static final String MAIN_DEEP_PARAMETER = "parameter";
    private static final String SUB_DEEP_LINK = "subDeepLink";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0010\u0011B\u0019\b\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000ej\u0002\b\u0007j\u0002\b\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath;", "", "kind", "Ljava/lang/Class;", "Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType;", "<init>", "(Ljava/lang/String;ILjava/lang/Class;)V", "BOTTOM_BAR_TYPE", "FINDER_SUB_TYPE", "valueArray", "", "getValueArray", "()[Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType;", "setValueArray", "([Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType;)V", "[Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType;", "DeepLinkType", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum DeepLinkPath {
        BOTTOM_BAR_TYPE(DeepLinkType.BottomBarType.class),
        FINDER_SUB_TYPE(DeepLinkType.FinderSubType.class);

        private DeepLinkType[] valueArray;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\nJ\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\nJ\u001a\u0010\u0010\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nJ\u001a\u0010\u0011\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$Companion;", "", "<init>", "()V", "getDeepLinkByPath", "Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType;", "deepLinkUri", "Landroid/net/Uri;", "getBottomBarTypeEnum", "mainPath", "", "getFinderTypeEnum", "subPath", "isMainDeepLinkValid", "", "isSubDeepLinkValid", "isBottomBarType", "isFinderSubDeepLinkType", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final DeepLinkType getBottomBarTypeEnum(String mainPath) {
                for (DeepLinkType.BottomBarType bottomBarType : DeepLinkType.BottomBarType.values()) {
                    if (mainPath != null && StringsKt.contains$default((CharSequence) mainPath, (CharSequence) bottomBarType.getPath(), false, 2, (Object) null)) {
                        return bottomBarType;
                    }
                }
                return DeepLinkType.BottomBarType.HOME_PAGE;
            }

            public final DeepLinkType getDeepLinkByPath(Uri deepLinkUri) {
                Intrinsics.checkNotNullParameter(deepLinkUri, "deepLinkUri");
                String queryParameter = deepLinkUri.getQueryParameter(BaymaxDeepLinkHandler.MAIN_DEEP_LINK);
                deepLinkUri.getQueryParameter(BaymaxDeepLinkHandler.MAIN_DEEP_PARAMETER);
                String queryParameter2 = deepLinkUri.getQueryParameter(BaymaxDeepLinkHandler.SUB_DEEP_LINK);
                if (isBottomBarType(queryParameter, queryParameter2)) {
                    return getBottomBarTypeEnum(queryParameter);
                }
                return isFinderSubDeepLinkType(queryParameter, queryParameter2) ? getFinderTypeEnum(queryParameter2) : DeepLinkType.BottomBarType.HOME_PAGE;
            }

            public final DeepLinkType getFinderTypeEnum(String subPath) {
                for (DeepLinkType.FinderSubType finderSubType : DeepLinkType.FinderSubType.values()) {
                    if (subPath != null && StringsKt.contains$default((CharSequence) subPath, (CharSequence) finderSubType.getPath(), false, 2, (Object) null)) {
                        return finderSubType;
                    }
                }
                return DeepLinkType.FinderSubType.PREVIEW_PATH;
            }

            public final boolean isBottomBarType(String mainPath, String subPath) {
                return isMainDeepLinkValid(mainPath) && !isSubDeepLinkValid(subPath);
            }

            public final boolean isFinderSubDeepLinkType(String mainPath, String subPath) {
                return isMainDeepLinkValid(mainPath) && isSubDeepLinkValid(subPath);
            }

            public final boolean isMainDeepLinkValid(String mainPath) {
                return mainPath != null && (StringsKt.isBlank(mainPath) ^ true);
            }

            public final boolean isSubDeepLinkValid(String subPath) {
                return (subPath == null || !(StringsKt.isBlank(subPath) ^ true) || StringsKt.equals(subPath, "null", true)) ? false : true;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType;", "", "BottomBarType", "FinderSubType", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public interface DeepLinkType {

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00102\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType$BottomBarType;", "Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType;", "", BaymaxDeepLinkHandler.MAIN_DEEP_LINK, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "HOME_PAGE", "MY_CENTER", "DYNAMIC_TYPE", "HYBRID_TYPE", HybridActionConstants.INTENT_TYPE_MY_PLAN, "SHDR_FINDER", "FINDER_PATH", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public enum BottomBarType implements DeepLinkType {
                HOME_PAGE("wdpr-shdr://dynamicPage?pageCategory=Home Page"),
                MY_CENTER("wdpr-shdr://dynamicPage?pageCategory=My Center"),
                DYNAMIC_TYPE("wdpr-shdr://dynamicPage?pageCategory="),
                HYBRID_TYPE(RouterUtil.HYBRID_TYPE),
                MY_PLAN("SHDRItineraryMyPlans"),
                SHDR_FINDER("SHDRFinder"),
                FINDER_PATH("wdpr-shdr://map/preview");

                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE;
                private static String[] PATH_VALUES;
                private final String path;

                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0002\u0010\bR$\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType$BottomBarType$Companion;", "", "<init>", "()V", "PATH_VALUES", "", "", "getPATH_VALUES", "()[Ljava/lang/String;", "setPATH_VALUES", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "createArray", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final String[] createArray() {
                        String[] strArr = new String[BottomBarType.values().length];
                        int length = BottomBarType.values().length;
                        for (int i = 0; i < length; i++) {
                            strArr[i] = BottomBarType.values()[i].getPath();
                        }
                        return strArr;
                    }

                    public final String[] getPATH_VALUES() {
                        return BottomBarType.PATH_VALUES;
                    }

                    public final void setPATH_VALUES(String[] strArr) {
                        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
                        BottomBarType.PATH_VALUES = strArr;
                    }
                }

                static {
                    Companion companion = new Companion(null);
                    INSTANCE = companion;
                    PATH_VALUES = companion.createArray();
                }

                BottomBarType(String str) {
                    this.path = str;
                }

                public static EnumEntries getEntries() {
                    return $ENTRIES;
                }

                public final String getPath() {
                    return this.path;
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \r2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType$FinderSubType;", "Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType;", "", BaymaxDeepLinkHandler.MAIN_DEEP_LINK, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "LIST_PATH", "PREVIEW_PATH", "IMMERSIVE_PATH", "CARD_PATH", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public enum FinderSubType implements DeepLinkType {
                LIST_PATH("wdpr-shdr://map/list"),
                PREVIEW_PATH("wdpr-shdr://map/preview"),
                IMMERSIVE_PATH("wdpr-shdr://map/immersive"),
                CARD_PATH("wdpr-shdr://map/card");

                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE;
                private static String[] PATH_VALUES;
                private final String path;

                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0002¢\u0006\u0002\u0010\bR$\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxDeepLinkHandler$DeepLinkPath$DeepLinkType$FinderSubType$Companion;", "", "<init>", "()V", "PATH_VALUES", "", "", "getPATH_VALUES", "()[Ljava/lang/String;", "setPATH_VALUES", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "createArray", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final String[] createArray() {
                        String[] strArr = new String[FinderSubType.values().length];
                        int length = FinderSubType.values().length;
                        for (int i = 0; i < length; i++) {
                            strArr[i] = FinderSubType.values()[i].getPath();
                        }
                        return strArr;
                    }

                    public final String[] getPATH_VALUES() {
                        return FinderSubType.PATH_VALUES;
                    }

                    public final void setPATH_VALUES(String[] strArr) {
                        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
                        FinderSubType.PATH_VALUES = strArr;
                    }
                }

                static {
                    Companion companion = new Companion(null);
                    INSTANCE = companion;
                    PATH_VALUES = companion.createArray();
                }

                FinderSubType(String str) {
                    this.path = str;
                }

                public static EnumEntries getEntries() {
                    return $ENTRIES;
                }

                public final String getPath() {
                    return this.path;
                }
            }
        }

        DeepLinkPath(Class cls) {
            this.valueArray = (DeepLinkType[]) cls.getEnumConstants();
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final DeepLinkType[] getValueArray() {
            return this.valueArray;
        }

        public final void setValueArray(DeepLinkType[] deepLinkTypeArr) {
            Intrinsics.checkNotNullParameter(deepLinkTypeArr, "<set-?>");
            this.valueArray = deepLinkTypeArr;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeepLinkPath.DeepLinkType.FinderSubType.values().length];
            try {
                iArr[DeepLinkPath.DeepLinkType.FinderSubType.LIST_PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeepLinkPath.DeepLinkType.FinderSubType.IMMERSIVE_PATH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeepLinkPath.DeepLinkType.FinderSubType.PREVIEW_PATH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeepLinkPath.DeepLinkType.FinderSubType.CARD_PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public BaymaxDeepLinkHandler() {
    }

    private final void handleFinder(FinderMapType mapType, BaymaxFinderDeepLinkAction finderDeepLinkAction, Uri deepLinkUri) {
        String lastPathSegment = deepLinkUri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        String queryParameter = deepLinkUri.getQueryParameter(DUMMYTYPE_PARAMETER);
        String str = queryParameter != null ? queryParameter : "";
        if (mapType != FinderMapType.MAP_CARD || TextUtils.isEmpty(lastPathSegment) || Intrinsics.areEqual(lastPathSegment, "card")) {
            finderDeepLinkAction.showFinderCategory(mapType, str);
        } else {
            finderDeepLinkAction.showFinderCategory(lastPathSegment, mapType, str);
        }
    }

    private final void handleMyPlan(MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntry, String ticketAndPassVid, Boolean isShowFacialPassEntry, MyPlanDeepLinkEvent myPlanDeeplinkAction, BaymaxFinderDeepLinkAction myPlanDeepLinkAction, Uri deepLinkUri, String hybridUrl) {
        myPlanDeepLinkAction.showMyPlanTab(myPlanType, ticketAndPassEntry, ticketAndPassVid, isShowFacialPassEntry, myPlanDeeplinkAction, deepLinkUri, hybridUrl);
    }

    public final void handleDeepLinking(MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntry, String ticketAndPassVid, Boolean isShowFacialPassEntry, MyPlanDeepLinkEvent deepLinkEvent, BaymaxFinderDeepLinkAction myPlanDeepLinkAction, Uri deepLinkUri, String deepLink) {
        Intrinsics.checkNotNullParameter(myPlanType, "myPlanType");
        Intrinsics.checkNotNullParameter(deepLinkEvent, "deepLinkEvent");
        Intrinsics.checkNotNullParameter(myPlanDeepLinkAction, "myPlanDeepLinkAction");
        Intrinsics.checkNotNullParameter(deepLinkUri, "deepLinkUri");
        handleMyPlan(myPlanType, ticketAndPassEntry, ticketAndPassVid, isShowFacialPassEntry, deepLinkEvent, myPlanDeepLinkAction, deepLinkUri, deepLink);
    }

    public final void handleDeepLinking(BaymaxFinderDeepLinkAction deepLinkAction, Uri deepLinkUri) {
        Intrinsics.checkNotNullParameter(deepLinkAction, "deepLinkAction");
        Intrinsics.checkNotNullParameter(deepLinkUri, "deepLinkUri");
        DeepLinkPath.DeepLinkType deepLinkByPath = DeepLinkPath.INSTANCE.getDeepLinkByPath(deepLinkUri);
        if (deepLinkByPath instanceof DeepLinkPath.DeepLinkType.BottomBarType) {
            deepLinkAction.showTabScreenByUri(deepLinkUri);
            return;
        }
        if (deepLinkByPath instanceof DeepLinkPath.DeepLinkType.FinderSubType) {
            Uri uri = Uri.parse(deepLinkUri.getQueryParameter(SUB_DEEP_LINK));
            int i = WhenMappings.$EnumSwitchMapping$0[((DeepLinkPath.DeepLinkType.FinderSubType) deepLinkByPath).ordinal()];
            if (i == 1) {
                FinderMapType finderMapType = FinderMapType.LIST;
                Intrinsics.checkNotNull(uri);
                handleFinder(finderMapType, deepLinkAction, uri);
                return;
            }
            if (i == 2) {
                FinderMapType finderMapType2 = FinderMapType.IMMERSE;
                Intrinsics.checkNotNull(uri);
                handleFinder(finderMapType2, deepLinkAction, uri);
            } else if (i == 3) {
                FinderMapType finderMapType3 = FinderMapType.PREVIEW;
                Intrinsics.checkNotNull(uri);
                handleFinder(finderMapType3, deepLinkAction, uri);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                FinderMapType finderMapType4 = FinderMapType.MAP_CARD;
                Intrinsics.checkNotNull(uri);
                handleFinder(finderMapType4, deepLinkAction, uri);
            }
        }
    }
}
