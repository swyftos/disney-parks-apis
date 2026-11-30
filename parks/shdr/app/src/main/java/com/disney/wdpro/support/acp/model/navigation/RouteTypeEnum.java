package com.disney.wdpro.support.acp.model.navigation;

import com.networkbench.agent.impl.harvest.ConfigurationName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/acp/model/navigation/RouteTypeEnum;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "KEY_UNKNOWN", "KEY_ARROW_LINE", "KEY_IMAGE_OVERLAY", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum RouteTypeEnum {
    KEY_UNKNOWN("unknown"),
    KEY_ARROW_LINE("arrowLine"),
    KEY_IMAGE_OVERLAY("imageOverlay");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static String[] PARAMS;
    private final String type;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0002¢\u0006\u0002\u0010\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006R$\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/acp/model/navigation/RouteTypeEnum$Companion;", "", "<init>", "()V", "PARAMS", "", "", "getPARAMS", "()[Ljava/lang/String;", "setPARAMS", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "createArray", "from", "Lcom/disney/wdpro/support/acp/model/navigation/RouteTypeEnum;", ConfigurationName.KEY, "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String[] createArray() {
            String[] strArr = new String[RouteTypeEnum.values().length];
            int length = RouteTypeEnum.values().length;
            for (int i = 0; i < length; i++) {
                strArr[i] = RouteTypeEnum.values()[i].getType();
            }
            return strArr;
        }

        public final RouteTypeEnum from(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (Intrinsics.areEqual(key, getPARAMS()[1])) {
                return RouteTypeEnum.KEY_ARROW_LINE;
            }
            return Intrinsics.areEqual(key, getPARAMS()[2]) ? RouteTypeEnum.KEY_IMAGE_OVERLAY : RouteTypeEnum.KEY_UNKNOWN;
        }

        public final String[] getPARAMS() {
            return RouteTypeEnum.PARAMS;
        }

        public final void setPARAMS(String[] strArr) {
            Intrinsics.checkNotNullParameter(strArr, "<set-?>");
            RouteTypeEnum.PARAMS = strArr;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        PARAMS = companion.createArray();
    }

    RouteTypeEnum(String str) {
        this.type = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
