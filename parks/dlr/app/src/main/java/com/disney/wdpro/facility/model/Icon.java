package com.disney.wdpro.facility.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facility/model/Icon;", "Ljava/io/Serializable;", "hexCharacter", "", "<init>", "(Ljava/lang/String;)V", "getHexCharacter", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Icon implements Serializable {

    @Nullable
    private final String hexCharacter;

    /* JADX WARN: Illegal instructions before constructor call */
    public Icon() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ Icon copy$default(Icon icon, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = icon.hexCharacter;
        }
        return icon.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    @NotNull
    public final Icon copy(@Nullable String hexCharacter) {
        return new Icon(hexCharacter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Icon) && Intrinsics.areEqual(this.hexCharacter, ((Icon) other).hexCharacter);
    }

    @Nullable
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    public int hashCode() {
        String str = this.hexCharacter;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "Icon(hexCharacter=" + this.hexCharacter + ")";
    }

    public Icon(@Nullable String str) {
        this.hexCharacter = str;
    }

    public /* synthetic */ Icon(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
