package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/Component;", "Ljava/io/Serializable;", "componentName", "", "contentType", "src", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getSrc", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Component implements Serializable {

    @NotNull
    private final String componentName;

    @NotNull
    private final String contentType;

    @NotNull
    private final String src;

    @NotNull
    private final String type;

    public Component(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "componentName");
        Intrinsics.checkNotNullParameter(str2, "contentType");
        Intrinsics.checkNotNullParameter(str3, "src");
        Intrinsics.checkNotNullParameter(str4, "type");
        this.componentName = str;
        this.contentType = str2;
        this.src = str3;
        this.type = str4;
    }

    public static /* synthetic */ Component copy$default(Component component, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = component.getComponentName();
        }
        if ((i & 2) != 0) {
            str2 = component.getContentType();
        }
        if ((i & 4) != 0) {
            str3 = component.getSrc();
        }
        if ((i & 8) != 0) {
            str4 = component.getType();
        }
        return component.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return getComponentName();
    }

    @NotNull
    public final String component2() {
        return getContentType();
    }

    @NotNull
    public final String component3() {
        return getSrc();
    }

    @NotNull
    public final String component4() {
        return getType();
    }

    @NotNull
    public final Component copy(@NotNull String componentName, @NotNull String contentType, @NotNull String src, @NotNull String type) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Component(componentName, contentType, src, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Component)) {
            return false;
        }
        Component component = (Component) other;
        return Intrinsics.areEqual(getComponentName(), component.getComponentName()) && Intrinsics.areEqual(getContentType(), component.getContentType()) && Intrinsics.areEqual(getSrc(), component.getSrc()) && Intrinsics.areEqual(getType(), component.getType());
    }

    @NotNull
    public String getComponentName() {
        return this.componentName;
    }

    @NotNull
    public String getContentType() {
        return this.contentType;
    }

    @NotNull
    public String getSrc() {
        return this.src;
    }

    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((getComponentName().hashCode() * 31) + getContentType().hashCode()) * 31) + getSrc().hashCode()) * 31) + getType().hashCode();
    }

    @NotNull
    public String toString() {
        return "Component(componentName=" + getComponentName() + ", contentType=" + getContentType() + ", src=" + getSrc() + ", type=" + getType() + ")";
    }
}
