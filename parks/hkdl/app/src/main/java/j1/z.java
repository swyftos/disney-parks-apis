package j1;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b¨\u0006#"}, d2 = {"Lj1/z;", "", "<init>", "()V", "Lj1/n;", "b", "Lj1/n;", "a", "()Lj1/n;", "ContainerColor", "Lu3/h;", "c", "F", "()F", "ContainerElevation", "Lj1/m0;", "d", "Lj1/m0;", "()Lj1/m0;", "ContainerShape", "e", "getFocusIndicatorColor", "FocusIndicatorColor", "f", "getListItemSelectedContainerColor", "ListItemSelectedContainerColor", "g", "getListItemSelectedLabelTextColor", "ListItemSelectedLabelTextColor", "h", "getListItemSelectedLeadingTrailingIconColor", "ListItemSelectedLeadingTrailingIconColor", "i", "getMenuListItemLeadingIconColor", "MenuListItemLeadingIconColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f18414a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final n ContainerColor = n.SurfaceContainer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerElevation = t.f18131a.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final m0 ContainerShape = m0.CornerExtraSmall;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final n FocusIndicatorColor = n.Secondary;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final n ListItemSelectedContainerColor = n.SecondaryContainer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final n ListItemSelectedLabelTextColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final n ListItemSelectedLeadingTrailingIconColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final n MenuListItemLeadingIconColor;

    static {
        n nVar = n.OnSecondaryContainer;
        ListItemSelectedLabelTextColor = nVar;
        ListItemSelectedLeadingTrailingIconColor = nVar;
        MenuListItemLeadingIconColor = nVar;
    }

    private z() {
    }

    public final n a() {
        return ContainerColor;
    }

    public final float b() {
        return ContainerElevation;
    }

    public final m0 c() {
        return ContainerShape;
    }
}
