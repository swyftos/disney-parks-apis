package com.bumptech.glide.integration.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/bumptech/glide/integration/compose/f;", "", "<init>", "()V", "a", "b", "c", "Lcom/bumptech/glide/integration/compose/f$a;", "Lcom/bumptech/glide/integration/compose/f$b;", "Lcom/bumptech/glide/integration/compose/f$c;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class f {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bumptech/glide/integration/compose/f$a;", "Lcom/bumptech/glide/integration/compose/f;", "<init>", "()V", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends f {
        public static final a a = new a();

        private a() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bumptech/glide/integration/compose/f$b;", "Lcom/bumptech/glide/integration/compose/f;", "<init>", "()V", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends f {
        public static final b a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.compose.f$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bumptech/glide/integration/compose/f$c;", "Lcom/bumptech/glide/integration/compose/f;", "Lug/a;", "dataSource", "<init>", "(Lug/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lug/a;", "getDataSource", "()Lug/a;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Success extends f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final ug.a dataSource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(ug.a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "dataSource");
            this.dataSource = aVar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && this.dataSource == ((Success) other).dataSource;
        }

        public int hashCode() {
            return this.dataSource.hashCode();
        }

        public String toString() {
            return "Success(dataSource=" + this.dataSource + ')';
        }
    }

    public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private f() {
    }
}
