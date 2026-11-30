package fk0;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.adapters.PolymorphicJsonAdapterFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aW\u0010\u0006\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00018\u00008\u0000 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00020\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "R", "Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;", "Lcom/squareup/moshi/JsonAdapter;", "fallbackJsonAdapter", "kotlin.jvm.PlatformType", "a", "(Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;Lcom/squareup/moshi/JsonAdapter;)Lcom/squareup/moshi/adapters/PolymorphicJsonAdapterFactory;", "remote_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoshiExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoshiExt.kt\ncom/salesforce/android/smi/remote/internal/adapters/MoshiExtKt\n*L\n1#1,31:1\n30#1:32\n*S KotlinDebug\n*F\n+ 1 MoshiExt.kt\ncom/salesforce/android/smi/remote/internal/adapters/MoshiExtKt\n*L\n13#1:32\n*E\n"})
public final class b {

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"fk0/b$a", "Lcom/squareup/moshi/JsonAdapter;", "", "Lcom/squareup/moshi/JsonReader;", "reader", "fromJson", "(Lcom/squareup/moshi/JsonReader;)Ljava/lang/Object;", "Lcom/squareup/moshi/JsonWriter;", "writer", "value", "", "toJson", "(Lcom/squareup/moshi/JsonWriter;Ljava/lang/Object;)V", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends JsonAdapter<Object> {
        final /* synthetic */ JsonAdapter<R> a;

        a(JsonAdapter<R> jsonAdapter) {
            this.a = jsonAdapter;
        }

        public Object fromJson(JsonReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return this.a.fromJson(reader);
        }

        public void toJson(JsonWriter writer, Object value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            this.a.toJson(writer, value);
        }
    }

    public static final <T, R> PolymorphicJsonAdapterFactory<T> a(@NotNull PolymorphicJsonAdapterFactory<T> polymorphicJsonAdapterFactory, @NotNull JsonAdapter<R> jsonAdapter) {
        Intrinsics.checkNotNullParameter(polymorphicJsonAdapterFactory, "<this>");
        Intrinsics.checkNotNullParameter(jsonAdapter, "fallbackJsonAdapter");
        return polymorphicJsonAdapterFactory.withFallbackJsonAdapter(new a(jsonAdapter));
    }
}
