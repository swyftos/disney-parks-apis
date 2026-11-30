package com.disney.wdpro.facialpass.Utils;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facialpass/Utils/FacialUrlManager;", "", "<init>", "()V", "getHybridUrlByType", "", "type", "Lcom/disney/wdpro/facialpass/Utils/FacialUrlManager$Type;", "facialPassEnvironment", "Lcom/disney/wdpro/facialpass/service/FacialPassEnvironment;", "Companion", "Type", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialUrlManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DYNAMIC_URL = "/universal-content/dynamic/";
    private static volatile FacialUrlManager instance;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/facialpass/Utils/FacialUrlManager$Companion;", "", "<init>", "()V", "instance", "Lcom/disney/wdpro/facialpass/Utils/FacialUrlManager;", "DYNAMIC_URL", "", "getInstance", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FacialUrlManager getInstance() {
            FacialUrlManager facialUrlManager;
            FacialUrlManager facialUrlManager2 = FacialUrlManager.instance;
            if (facialUrlManager2 != null) {
                return facialUrlManager2;
            }
            synchronized (this) {
                facialUrlManager = FacialUrlManager.instance;
                if (facialUrlManager == null) {
                    facialUrlManager = new FacialUrlManager();
                    FacialUrlManager.instance = facialUrlManager;
                }
            }
            return facialUrlManager;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facialpass/Utils/FacialUrlManager$Type;", "", "<init>", "(Ljava/lang/String;I)V", "FACE_PHOTO", "ID_PHOTO", "ACTIVATED_TOGGLE", "ACTIVATED_LEARN_MORE", "HOW_TO_ACTIVATE", "ACTIVATION_TC", "OPT_IN_TC", "OPT_OUT_TC", "COMMON_ID_PHOTO", "COMMON_PASSPORT", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum Type {
        FACE_PHOTO,
        ID_PHOTO,
        ACTIVATED_TOGGLE,
        ACTIVATED_LEARN_MORE,
        HOW_TO_ACTIVATE,
        ACTIVATION_TC,
        OPT_IN_TC,
        OPT_OUT_TC,
        COMMON_ID_PHOTO,
        COMMON_PASSPORT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.FACE_PHOTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.ID_PHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Type.ACTIVATED_TOGGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Type.ACTIVATED_LEARN_MORE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Type.HOW_TO_ACTIVATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Type.ACTIVATION_TC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Type.OPT_IN_TC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Type.OPT_OUT_TC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Type.COMMON_ID_PHOTO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Type.COMMON_PASSPORT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String getHybridUrlByType(Type type, FacialPassEnvironment facialPassEnvironment) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(facialPassEnvironment, "facialPassEnvironment");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                str = FacialPassConstants.REAL_NAME_FACE_PHOTO_GUIDE_LINE_URL;
                break;
            case 2:
                str = FacialPassConstants.REAL_NAME_ID_PHOTO_GUIDE_LINE_URL;
                break;
            case 3:
                str = FacialPassConstants.REAL_NAME_ACTIVATED_POP_UP_URL;
                break;
            case 4:
                str = FacialPassConstants.REAL_NAME_LEARN_MORE_URL;
                break;
            case 5:
                str = FacialPassConstants.REAL_NAME_HOW_TO_ACTIVATE_URL;
                break;
            case 6:
                str = FacialPassConstants.REAL_NAME_PASS_ACTIVATE_URL;
                break;
            case 7:
                str = FacialPassConstants.REAL_NAME_PASS_OPT_IN_URL;
                break;
            case 8:
                str = FacialPassConstants.REAL_NAME_PASS_OPT_OUT_URL;
                break;
            case 9:
                str = FacialPassConstants.COMMON_ID_PHOTO_GUIDE_LINE_URL;
                break;
            case 10:
                str = FacialPassConstants.COMMON_PASSPORT_GUIDE_LINE_URL;
                break;
            default:
                str = "";
                break;
        }
        return facialPassEnvironment.getStaticBaseUrl() + DYNAMIC_URL + str + Locale.getDefault().getLanguage();
    }
}
