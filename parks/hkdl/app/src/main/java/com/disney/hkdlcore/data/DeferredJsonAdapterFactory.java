package com.disney.hkdlcore.data;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlcore/data/DeferredJsonAdapterFactory;", "Lcom/squareup/moshi/JsonAdapter$e;", "<init>", "()V", "Ljava/lang/reflect/Type;", "type", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "annotations", "Lcom/squareup/moshi/q;", "moshi", "Lcom/squareup/moshi/JsonAdapter;", "create", "(Ljava/lang/reflect/Type;Ljava/util/Set;Lcom/squareup/moshi/q;)Lcom/squareup/moshi/JsonAdapter;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DeferredJsonAdapterFactory implements JsonAdapter.e {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.disney.hkdlcore.data.DeferredJsonAdapterFactory$create$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"com/disney/hkdlcore/data/DeferredJsonAdapterFactory$create$1", "Lcom/squareup/moshi/JsonAdapter;", C4Constants.LogDomain.DEFAULT, "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Ljava/lang/Object;", "Lcom/squareup/moshi/o;", "writer", "value", C4Constants.LogDomain.DEFAULT, "toJson", "(Lcom/squareup/moshi/o;Ljava/lang/Object;)V", "delegate$delegate", "Lkotlin/Lazy;", "getDelegate", "()Lcom/squareup/moshi/JsonAdapter;", "delegate", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AnonymousClass1 extends JsonAdapter<Object> {

        /* JADX INFO: renamed from: delegate$delegate, reason: from kotlin metadata */
        private final Lazy delegate;

        AnonymousClass1(final q qVar, final DeferredJsonAdapterFactory deferredJsonAdapterFactory, final Type type, final Set<? extends Annotation> set) {
            this.delegate = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.data.a
                public final Object invoke() {
                    return qVar.j(deferredJsonAdapterFactory, type, set);
                }
            });
        }

        private final JsonAdapter<Object> getDelegate() {
            Object value = this.delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (JsonAdapter) value;
        }

        public Object fromJson(i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return getDelegate().fromJson(reader);
        }

        public void toJson(o writer, Object value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            getDelegate().toJson(writer, value);
        }
    }

    public JsonAdapter<?> create(Type type, Set<? extends Annotation> annotations, q moshi) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        return new AnonymousClass1(moshi, this, type, CollectionsKt.toSet(CollectionsKt.filterNotNull(annotations)));
    }
}
