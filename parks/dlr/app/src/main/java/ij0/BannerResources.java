package ij0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ij0.j, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"Lij0/j;", "", "", TextBundle.TEXT_ENTRY, "Landroidx/compose/ui/graphics/i0;", "backGroundColor", "Ll2/d;", "icon", "<init>", "(Ljava/lang/String;JLl2/d;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "J", "()J", "Ll2/d;", "()Ll2/d;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class BannerResources {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long backGroundColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final l2.d icon;

    public /* synthetic */ BannerResources(String str, long j, l2.d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, dVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBackGroundColor() {
        return this.backGroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final l2.d getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerResources)) {
            return false;
        }
        BannerResources bannerResources = (BannerResources) other;
        return Intrinsics.areEqual(this.text, bannerResources.text) && androidx.compose.ui.graphics.i0.s(this.backGroundColor, bannerResources.backGroundColor) && Intrinsics.areEqual(this.icon, bannerResources.icon);
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + androidx.compose.ui.graphics.i0.y(this.backGroundColor)) * 31) + this.icon.hashCode();
    }

    @NotNull
    public String toString() {
        return "BannerResources(text=" + this.text + ", backGroundColor=" + androidx.compose.ui.graphics.i0.z(this.backGroundColor) + ", icon=" + this.icon + ")";
    }

    private BannerResources(String str, long j, l2.d dVar) {
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(dVar, "icon");
        this.text = str;
        this.backGroundColor = j;
        this.icon = dVar;
    }
}
