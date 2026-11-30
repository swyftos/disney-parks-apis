package oo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Loo/a;", "Lg/a;", "", "Lz70/b;", "mapFeatureToggle", "<init>", "(Lz70/b;)V", "result", "", "b", "(I)V", "Lz70/b;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements g.a<Integer> {

    @NotNull
    private final z70.b mapFeatureToggle;

    public a(@NotNull z70.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        this.mapFeatureToggle = bVar;
    }

    public /* bridge */ /* synthetic */ void a(Object obj) {
        b(((Number) obj).intValue());
    }

    public void b(int result) {
        if (result == -1) {
            this.mapFeatureToggle.b(true);
        } else if (result == 0 || result == 99) {
            this.mapFeatureToggle.b(false);
        }
    }
}
