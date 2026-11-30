package bq;

import fp.Breadcrumb;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0012J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0012J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u0012J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0012J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0012J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u0012J\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u001a\u0010\"\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lbq/a;", "Lep/d;", "Lep/a;", "breadcrumbManager", "Lbq/c;", "resourceWrapper", "<init>", "(Lep/a;Lbq/c;)V", StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, "attributes", StringUtils.EMPTY, "k", "(Ljava/util/Map;)V", StringUtils.EMPTY, "throwable", "l", "(Ljava/lang/Throwable;)V", "h", "m", "n", "i", "c", "o", "f", "g", "e", "j", "Lcq/b;", "result", "b", "(Ljava/lang/Throwable;Lcq/b;)V", "Lbq/c;", "moduleName", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends ep.d {

    @NotNull
    private static final String BREADCRUMB_NAME = "FnbCommonsLocationValidator";

    @NotNull
    private final String moduleName;

    @NotNull
    private final c resourceWrapper;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(@NotNull ep.a aVar, @NotNull c cVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "breadcrumbManager");
        Intrinsics.checkNotNullParameter(cVar, "resourceWrapper");
        this.resourceWrapper = cVar;
        this.moduleName = BREADCRUMB_NAME;
    }

    private final void k(Map<String, ? extends Object> attributes) {
        getModuleName();
        Objects.toString(attributes);
        a(new Breadcrumb(getModuleName(), attributes));
    }

    public final void b(@NotNull Throwable throwable, @NotNull cq.b result) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(result, "result");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.a(result));
        k(mapA);
    }

    public final void c(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.c());
        k(mapA);
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getModuleName() {
        return this.moduleName;
    }

    public final void e(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.k());
        k(mapA);
    }

    public final void f(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.g());
        k(mapA);
    }

    public final void g(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.i());
        k(mapA);
    }

    public final void h(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.d());
        k(mapA);
    }

    public final void i(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.h());
        k(mapA);
    }

    public final void j(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.l());
        k(mapA);
    }

    public final void l(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.f());
        k(mapA);
    }

    public final void m(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.e());
        k(mapA);
    }

    public final void n(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.j());
        k(mapA);
    }

    public final void o(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Map<String, ? extends Object> mapA = ep.e.a(throwable);
        mapA.put(Breadcrumb.MESSAGE_KEY, this.resourceWrapper.b());
        k(mapA);
    }
}
