package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/WebCoordinatorConfig;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "plugins", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/WebCoordinatorPlugin;", "entryPoints", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/WebCoordinatorEntryPoint;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getPlugins", "()Ljava/util/List;", "getEntryPoints", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class WebCoordinatorConfig {
    public static final int $stable = 8;
    private final List<WebCoordinatorEntryPoint> entryPoints;
    private final String id;
    private final List<WebCoordinatorPlugin> plugins;

    public WebCoordinatorConfig(String str, List<WebCoordinatorPlugin> list, List<WebCoordinatorEntryPoint> list2) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(list, "plugins");
        Intrinsics.checkNotNullParameter(list2, "entryPoints");
        this.id = str;
        this.plugins = list;
        this.entryPoints = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebCoordinatorConfig copy$default(WebCoordinatorConfig webCoordinatorConfig, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webCoordinatorConfig.id;
        }
        if ((i & 2) != 0) {
            list = webCoordinatorConfig.plugins;
        }
        if ((i & 4) != 0) {
            list2 = webCoordinatorConfig.entryPoints;
        }
        return webCoordinatorConfig.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<WebCoordinatorPlugin> component2() {
        return this.plugins;
    }

    public final List<WebCoordinatorEntryPoint> component3() {
        return this.entryPoints;
    }

    public final WebCoordinatorConfig copy(String id, List<WebCoordinatorPlugin> plugins, List<WebCoordinatorEntryPoint> entryPoints) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        Intrinsics.checkNotNullParameter(entryPoints, "entryPoints");
        return new WebCoordinatorConfig(id, plugins, entryPoints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebCoordinatorConfig)) {
            return false;
        }
        WebCoordinatorConfig webCoordinatorConfig = (WebCoordinatorConfig) other;
        return Intrinsics.areEqual(this.id, webCoordinatorConfig.id) && Intrinsics.areEqual(this.plugins, webCoordinatorConfig.plugins) && Intrinsics.areEqual(this.entryPoints, webCoordinatorConfig.entryPoints);
    }

    public final List<WebCoordinatorEntryPoint> getEntryPoints() {
        return this.entryPoints;
    }

    public final String getId() {
        return this.id;
    }

    public final List<WebCoordinatorPlugin> getPlugins() {
        return this.plugins;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.plugins.hashCode()) * 31) + this.entryPoints.hashCode();
    }

    public String toString() {
        return "WebCoordinatorConfig(id=" + this.id + ", plugins=" + this.plugins + ", entryPoints=" + this.entryPoints + ")";
    }

    public /* synthetic */ WebCoordinatorConfig(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "quick-start" : str, list, list2);
    }
}
