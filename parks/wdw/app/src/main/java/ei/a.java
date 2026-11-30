package ei;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \r2\u00020\u0001:\u0001\u000fJ\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0016\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0017"}, d2 = {"Lei/a;", ResidentOffersDataFactory.EMPTY_STRING, "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "Lorg/json/JSONObject;", "d", "()Lorg/json/JSONObject;", "a", "I", "index", "b", "Ljava/lang/String;", "name", "c", "value", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String value;

    /* JADX INFO: renamed from: ei.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lei/a$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "Lei/a;", "customVars", "Lorg/json/JSONObject;", "a", "([Lei/a;)Lorg/json/JSONObject;", ResidentOffersDataFactory.EMPTY_STRING, "MIN_VALID_INDEX", "I", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCustomVar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomVar.kt\ncom/contentsquare/android/api/model/CustomVar$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,109:1\n13579#2,2:110\n*S KotlinDebug\n*F\n+ 1 CustomVar.kt\ncom/contentsquare/android/api/model/CustomVar$Companion\n*L\n50#1:110,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final JSONObject a(@NotNull a[] customVars) throws JSONException {
            Intrinsics.checkNotNullParameter(customVars, "customVars");
            JSONObject jSONObject = new JSONObject();
            for (a aVar : customVars) {
                jSONObject.put(String.valueOf(aVar.getIndex()), aVar.d());
            }
            return jSONObject;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final JSONObject d() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(this.name, this.value);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(name, value)");
        return jSONObjectPut;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return this.index == aVar.index && Intrinsics.areEqual(this.name, aVar.name) && Intrinsics.areEqual(this.value, aVar.value);
    }

    public int hashCode() {
        return this.value.hashCode() + ((this.name.hashCode() + (this.index * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "CustomVar(index=" + this.index + ", name=" + this.name + ", value=" + this.value + ')';
    }
}
