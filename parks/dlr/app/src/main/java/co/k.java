package co;

import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR,\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\u001c\u0082\u0001\u0004\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lco/k;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lco/l;", "primaryCta", "Lco/l;", "b", "()Lco/l;", "c", "(Lco/l;)V", "secondaryCta", "getSecondaryCta", "Lkotlin/Lazy;", "moduleCta", "Lkotlin/Lazy;", "a", "()Lkotlin/Lazy;", "setModuleCta", "(Lkotlin/Lazy;)V", "sortingKey", "getSortingKey", "setSortingKey", "(Ljava/lang/String;)V", "Lco/d;", "Lco/e;", "Lco/r;", "Lco/s;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class k implements com.disney.wdpro.commons.adapter.g {

    @Nullable
    private final transient String id;

    @Nullable
    private transient Lazy<MapPinCTA> moduleCta;

    @Nullable
    private transient MapPinCTA primaryCta;

    @Nullable
    private final transient MapPinCTA secondaryCta;

    @NotNull
    private transient String sortingKey;

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public Lazy<MapPinCTA> a() {
        return this.moduleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public MapPinCTA getPrimaryCta() {
        return this.primaryCta;
    }

    public void c(@Nullable MapPinCTA mapPinCTA) {
        this.primaryCta = mapPinCTA;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    private k() {
        this.sortingKey = "";
    }
}
