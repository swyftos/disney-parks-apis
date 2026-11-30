package l60;

import com.disney.wdpro.service.business.APIConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l60.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\rR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\t\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001c\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\"\u0010#\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010'R\"\u0010+\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010'¨\u0006."}, d2 = {"Ll60/a;", "", "", APIConstants.JsonKeys.NAME, "lottieUrl", "Ll60/b;", "state", "", "playEnterAnimation", "playExitAnimation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ll60/b;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "Ll60/b;", "e", "()Ll60/b;", "i", "(Ll60/b;)V", "Z", "getPlayEnterAnimation$recommender_lib_release", "()Z", "setPlayEnterAnimation$recommender_lib_release", "(Z)V", "getPlayExitAnimation$recommender_lib_release", "setPlayExitAnimation$recommender_lib_release", "leftMargin", "I", "a", "g", "(I)V", "rightMargin", "d", "h", "width", "f", "j", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TabMenuModel {
    private int leftMargin;
    private final String lottieUrl;
    private final String name;
    private boolean playEnterAnimation;
    private boolean playExitAnimation;
    private int rightMargin;
    private b state;
    private int width;

    @JvmOverloads
    public TabMenuModel(String str, String str2, b bVar, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, APIConstants.JsonKeys.NAME);
        Intrinsics.checkNotNullParameter(bVar, "state");
        this.name = str;
        this.lottieUrl = str2;
        this.state = bVar;
        this.playEnterAnimation = z;
        this.playExitAnimation = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getLeftMargin() {
        return this.leftMargin;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getRightMargin() {
        return this.rightMargin;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final b getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabMenuModel)) {
            return false;
        }
        TabMenuModel tabMenuModel = (TabMenuModel) other;
        return Intrinsics.areEqual(this.name, tabMenuModel.name) && Intrinsics.areEqual(this.lottieUrl, tabMenuModel.lottieUrl) && this.state == tabMenuModel.state && this.playEnterAnimation == tabMenuModel.playEnterAnimation && this.playExitAnimation == tabMenuModel.playExitAnimation;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public final void g(int i) {
        this.leftMargin = i;
    }

    public final void h(int i) {
        this.rightMargin = i;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.lottieUrl;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.state.hashCode()) * 31) + Boolean.hashCode(this.playEnterAnimation)) * 31) + Boolean.hashCode(this.playExitAnimation);
    }

    public final void i(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.state = bVar;
    }

    public final void j(int i) {
        this.width = i;
    }

    public String toString() {
        return "TabMenuModel(name=" + this.name + ", lottieUrl=" + this.lottieUrl + ", state=" + this.state + ", playEnterAnimation=" + this.playEnterAnimation + ", playExitAnimation=" + this.playExitAnimation + ")";
    }

    public /* synthetic */ TabMenuModel(String str, String str2, b bVar, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? b.NEUTRAL : bVar, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }
}
