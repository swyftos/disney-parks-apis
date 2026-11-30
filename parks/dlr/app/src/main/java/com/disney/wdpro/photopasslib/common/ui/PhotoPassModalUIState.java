package com.disney.wdpro.photopasslib.common.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState;", "T", "", "<init>", "()V", "Show", "Hide", "Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState$Hide;", "Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState$Show;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PhotoPassModalUIState<T> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState$Hide;", "Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState;", "", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hide extends PhotoPassModalUIState {
        public static final int $stable = 0;

        @NotNull
        public static final Hide INSTANCE = new Hide();

        private Hide() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState$Show;", "T", "Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState$Show;", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Show<T> extends PhotoPassModalUIState<T> {
        public static final int $stable = 0;
        private final T data;

        public Show(T t) {
            super(null);
            this.data = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Show copy$default(Show show, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = show.data;
            }
            return show.copy(obj);
        }

        public final T component1() {
            return this.data;
        }

        @NotNull
        public final Show<T> copy(T data) {
            return new Show<>(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Show) && Intrinsics.areEqual(this.data, ((Show) other).data);
        }

        public final T getData() {
            return this.data;
        }

        public int hashCode() {
            T t = this.data;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        @NotNull
        public String toString() {
            return "Show(data=" + this.data + ")";
        }
    }

    public /* synthetic */ PhotoPassModalUIState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PhotoPassModalUIState() {
    }
}
