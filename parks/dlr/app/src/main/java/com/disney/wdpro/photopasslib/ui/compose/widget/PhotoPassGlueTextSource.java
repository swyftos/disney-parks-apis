package com.disney.wdpro.photopasslib.ui.compose.widget;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource;", "", "<init>", "()V", "FromResource", "FromString", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource$FromResource;", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource$FromString;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PhotoPassGlueTextSource {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource$FromString;", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FromString extends PhotoPassGlueTextSource {
        public static final int $stable = 0;

        @NotNull
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FromString(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
        }

        public static /* synthetic */ FromString copy$default(FromString fromString, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fromString.text;
            }
            return fromString.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final FromString copy(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new FromString(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FromString) && Intrinsics.areEqual(this.text, ((FromString) other).text);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "FromString(text=" + this.text + ")";
        }
    }

    public /* synthetic */ PhotoPassGlueTextSource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PhotoPassGlueTextSource() {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0018\u0010\u000f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource$FromResource;", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource;", "resId", "", "formatArgs", "", "", "<init>", "(I[Ljava/lang/Object;)V", "getResId", "()I", "getFormatArgs", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "component1", "component2", "copy", "(I[Ljava/lang/Object;)Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassGlueTextSource$FromResource;", "equals", "", "other", "hashCode", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FromResource extends PhotoPassGlueTextSource {
        public static final int $stable = 8;

        @NotNull
        private final Object[] formatArgs;
        private final int resId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FromResource(int i, @NotNull Object[] objArr) {
            super(null);
            Intrinsics.checkNotNullParameter(objArr, "formatArgs");
            this.resId = i;
            this.formatArgs = objArr;
        }

        public static /* synthetic */ FromResource copy$default(FromResource fromResource, int i, Object[] objArr, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = fromResource.resId;
            }
            if ((i2 & 2) != 0) {
                objArr = fromResource.formatArgs;
            }
            return fromResource.copy(i, objArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Object[] getFormatArgs() {
            return this.formatArgs;
        }

        @NotNull
        public final FromResource copy(int resId, @NotNull Object[] formatArgs) {
            Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
            return new FromResource(resId, formatArgs);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FromResource)) {
                return false;
            }
            FromResource fromResource = (FromResource) other;
            return this.resId == fromResource.resId && Intrinsics.areEqual(this.formatArgs, fromResource.formatArgs);
        }

        @NotNull
        public final Object[] getFormatArgs() {
            return this.formatArgs;
        }

        public final int getResId() {
            return this.resId;
        }

        public int hashCode() {
            return (Integer.hashCode(this.resId) * 31) + Arrays.hashCode(this.formatArgs);
        }

        @NotNull
        public String toString() {
            return "FromResource(resId=" + this.resId + ", formatArgs=" + Arrays.toString(this.formatArgs) + ")";
        }

        public /* synthetic */ FromResource(int i, Object[] objArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? new Object[0] : objArr);
        }
    }
}
