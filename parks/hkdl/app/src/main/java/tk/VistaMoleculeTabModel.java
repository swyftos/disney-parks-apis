package tk;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tk.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b'\b\u0087\b\u0018\u0000 52\u00020\u0001:\u0001\u0016B\u008d\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0096\u0001\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u00101\u001a\u0004\b'\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b)\u00103\u001a\u0004\b/\u0010\u0019R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b$\u00103\u001a\u0004\b+\u0010\u0019R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b4\u00102R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00102¨\u00066"}, d2 = {"Ltk/g;", C4Constants.LogDomain.DEFAULT, "Ltk/h;", "label", "Ltk/f;", "selectedIconModel", "unselectedIconModel", C4Constants.LogDomain.DEFAULT, "selected", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "onTap", "showNotification", C4Constants.LogDomain.DEFAULT, "notificationCount", C4Constants.LogDomain.DEFAULT, "notificationTextSingular", "notificationTextPlural", "tabIndex", "totalTabs", "<init>", "(Ltk/h;Ltk/f;Ltk/f;ZLkotlin/jvm/functions/Function0;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "a", "(Ltk/h;Ltk/f;Ltk/f;ZLkotlin/jvm/functions/Function0;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Ltk/g;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ltk/h;", "c", "()Ltk/h;", "b", "Ltk/f;", "i", "()Ltk/f;", "m", "d", "Z", "h", "()Z", "e", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "f", "j", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/String;", "k", "l", "vista-components_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VistaMoleculeTabModel {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final VistaMoleculeTextModel label;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final VistaMoleculeIconModel selectedIconModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final VistaMoleculeIconModel unselectedIconModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean selected;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final Function0<Unit> onTap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final boolean showNotification;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final Integer notificationCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String notificationTextSingular;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String notificationTextPlural;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final Integer tabIndex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final Integer totalTabs;

    /* JADX INFO: renamed from: tk.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008f\u0001\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ltk/g$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "label", "Ltk/f;", "selectedIconModel", "unselectedIconModel", C4Constants.LogDomain.DEFAULT, "selected", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "onTap", "showNotification", C4Constants.LogDomain.DEFAULT, "notificationCount", "notificationTextSingular", "notificationTextPlural", "tabIndex", "totalTabs", "Ltk/g;", "a", "(Ljava/lang/String;Ltk/f;Ltk/f;ZLkotlin/jvm/functions/Function0;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Ltk/g;", "vista-components_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VistaMoleculeTabModel b(Companion companion, String str, VistaMoleculeIconModel vistaMoleculeIconModel, VistaMoleculeIconModel vistaMoleculeIconModel2, boolean z, Function0 function0, boolean z2, Integer num, String str2, String str3, Integer num2, Integer num3, int i, Object obj) {
            if ((i & 2) != 0) {
                vistaMoleculeIconModel = null;
            }
            if ((i & 4) != 0) {
                vistaMoleculeIconModel2 = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            if ((i & 16) != 0) {
                function0 = null;
            }
            if ((i & 32) != 0) {
                z2 = false;
            }
            if ((i & 64) != 0) {
                num = null;
            }
            if ((i & 128) != 0) {
                str2 = null;
            }
            if ((i & 256) != 0) {
                str3 = null;
            }
            if ((i & 512) != 0) {
                num2 = null;
            }
            if ((i & 1024) != 0) {
                num3 = null;
            }
            return companion.a(str, vistaMoleculeIconModel, vistaMoleculeIconModel2, z, function0, z2, num, str2, str3, num2, num3);
        }

        public final VistaMoleculeTabModel a(String label, VistaMoleculeIconModel selectedIconModel, VistaMoleculeIconModel unselectedIconModel, boolean selected, Function0<Unit> onTap, boolean showNotification, Integer notificationCount, String notificationTextSingular, String notificationTextPlural, Integer tabIndex, Integer totalTabs) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new VistaMoleculeTabModel(new VistaMoleculeTextModel(label, null, 2, null), selectedIconModel, unselectedIconModel, selected, onTap, showNotification, notificationCount, notificationTextSingular, notificationTextPlural, tabIndex, totalTabs);
        }

        private Companion() {
        }
    }

    public VistaMoleculeTabModel() {
        this(null, null, null, false, null, false, null, null, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VistaMoleculeTabModel b(VistaMoleculeTabModel vistaMoleculeTabModel, VistaMoleculeTextModel vistaMoleculeTextModel, VistaMoleculeIconModel vistaMoleculeIconModel, VistaMoleculeIconModel vistaMoleculeIconModel2, boolean z, Function0 function0, boolean z2, Integer num, String str, String str2, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            vistaMoleculeTextModel = vistaMoleculeTabModel.label;
        }
        if ((i & 2) != 0) {
            vistaMoleculeIconModel = vistaMoleculeTabModel.selectedIconModel;
        }
        if ((i & 4) != 0) {
            vistaMoleculeIconModel2 = vistaMoleculeTabModel.unselectedIconModel;
        }
        if ((i & 8) != 0) {
            z = vistaMoleculeTabModel.selected;
        }
        if ((i & 16) != 0) {
            function0 = vistaMoleculeTabModel.onTap;
        }
        if ((i & 32) != 0) {
            z2 = vistaMoleculeTabModel.showNotification;
        }
        if ((i & 64) != 0) {
            num = vistaMoleculeTabModel.notificationCount;
        }
        if ((i & 128) != 0) {
            str = vistaMoleculeTabModel.notificationTextSingular;
        }
        if ((i & 256) != 0) {
            str2 = vistaMoleculeTabModel.notificationTextPlural;
        }
        if ((i & 512) != 0) {
            num2 = vistaMoleculeTabModel.tabIndex;
        }
        if ((i & 1024) != 0) {
            num3 = vistaMoleculeTabModel.totalTabs;
        }
        Integer num4 = num2;
        Integer num5 = num3;
        String str3 = str;
        String str4 = str2;
        boolean z3 = z2;
        Integer num6 = num;
        Function0 function1 = function0;
        VistaMoleculeIconModel vistaMoleculeIconModel3 = vistaMoleculeIconModel2;
        return vistaMoleculeTabModel.a(vistaMoleculeTextModel, vistaMoleculeIconModel, vistaMoleculeIconModel3, z, function1, z3, num6, str3, str4, num4, num5);
    }

    public final VistaMoleculeTabModel a(VistaMoleculeTextModel label, VistaMoleculeIconModel selectedIconModel, VistaMoleculeIconModel unselectedIconModel, boolean selected, Function0<Unit> onTap, boolean showNotification, Integer notificationCount, String notificationTextSingular, String notificationTextPlural, Integer tabIndex, Integer totalTabs) {
        return new VistaMoleculeTabModel(label, selectedIconModel, unselectedIconModel, selected, onTap, showNotification, notificationCount, notificationTextSingular, notificationTextPlural, tabIndex, totalTabs);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final VistaMoleculeTextModel getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getNotificationCount() {
        return this.notificationCount;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getNotificationTextPlural() {
        return this.notificationTextPlural;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VistaMoleculeTabModel)) {
            return false;
        }
        VistaMoleculeTabModel vistaMoleculeTabModel = (VistaMoleculeTabModel) other;
        return Intrinsics.areEqual(this.label, vistaMoleculeTabModel.label) && Intrinsics.areEqual(this.selectedIconModel, vistaMoleculeTabModel.selectedIconModel) && Intrinsics.areEqual(this.unselectedIconModel, vistaMoleculeTabModel.unselectedIconModel) && this.selected == vistaMoleculeTabModel.selected && Intrinsics.areEqual(this.onTap, vistaMoleculeTabModel.onTap) && this.showNotification == vistaMoleculeTabModel.showNotification && Intrinsics.areEqual(this.notificationCount, vistaMoleculeTabModel.notificationCount) && Intrinsics.areEqual(this.notificationTextSingular, vistaMoleculeTabModel.notificationTextSingular) && Intrinsics.areEqual(this.notificationTextPlural, vistaMoleculeTabModel.notificationTextPlural) && Intrinsics.areEqual(this.tabIndex, vistaMoleculeTabModel.tabIndex) && Intrinsics.areEqual(this.totalTabs, vistaMoleculeTabModel.totalTabs);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getNotificationTextSingular() {
        return this.notificationTextSingular;
    }

    public final Function0<Unit> g() {
        return this.onTap;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        VistaMoleculeTextModel vistaMoleculeTextModel = this.label;
        int iHashCode = (vistaMoleculeTextModel == null ? 0 : vistaMoleculeTextModel.hashCode()) * 31;
        VistaMoleculeIconModel vistaMoleculeIconModel = this.selectedIconModel;
        int iHashCode2 = (iHashCode + (vistaMoleculeIconModel == null ? 0 : vistaMoleculeIconModel.hashCode())) * 31;
        VistaMoleculeIconModel vistaMoleculeIconModel2 = this.unselectedIconModel;
        int iHashCode3 = (((iHashCode2 + (vistaMoleculeIconModel2 == null ? 0 : vistaMoleculeIconModel2.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31;
        Function0<Unit> function0 = this.onTap;
        int iHashCode4 = (((iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31) + Boolean.hashCode(this.showNotification)) * 31;
        Integer num = this.notificationCount;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.notificationTextSingular;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.notificationTextPlural;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.tabIndex;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.totalTabs;
        return iHashCode8 + (num3 != null ? num3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final VistaMoleculeIconModel getSelectedIconModel() {
        return this.selectedIconModel;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getShowNotification() {
        return this.showNotification;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Integer getTabIndex() {
        return this.tabIndex;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Integer getTotalTabs() {
        return this.totalTabs;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final VistaMoleculeIconModel getUnselectedIconModel() {
        return this.unselectedIconModel;
    }

    public String toString() {
        return "VistaMoleculeTabModel(label=" + this.label + ", selectedIconModel=" + this.selectedIconModel + ", unselectedIconModel=" + this.unselectedIconModel + ", selected=" + this.selected + ", onTap=" + this.onTap + ", showNotification=" + this.showNotification + ", notificationCount=" + this.notificationCount + ", notificationTextSingular=" + this.notificationTextSingular + ", notificationTextPlural=" + this.notificationTextPlural + ", tabIndex=" + this.tabIndex + ", totalTabs=" + this.totalTabs + ")";
    }

    public VistaMoleculeTabModel(VistaMoleculeTextModel vistaMoleculeTextModel, VistaMoleculeIconModel vistaMoleculeIconModel, VistaMoleculeIconModel vistaMoleculeIconModel2, boolean z, Function0<Unit> function0, boolean z2, Integer num, String str, String str2, Integer num2, Integer num3) {
        this.label = vistaMoleculeTextModel;
        this.selectedIconModel = vistaMoleculeIconModel;
        this.unselectedIconModel = vistaMoleculeIconModel2;
        this.selected = z;
        this.onTap = function0;
        this.showNotification = z2;
        this.notificationCount = num;
        this.notificationTextSingular = str;
        this.notificationTextPlural = str2;
        this.tabIndex = num2;
        this.totalTabs = num3;
    }

    public /* synthetic */ VistaMoleculeTabModel(VistaMoleculeTextModel vistaMoleculeTextModel, VistaMoleculeIconModel vistaMoleculeIconModel, VistaMoleculeIconModel vistaMoleculeIconModel2, boolean z, Function0 function0, boolean z2, Integer num, String str, String str2, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : vistaMoleculeTextModel, (i & 2) != 0 ? null : vistaMoleculeIconModel, (i & 4) != 0 ? null : vistaMoleculeIconModel2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : function0, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : num3);
    }
}
