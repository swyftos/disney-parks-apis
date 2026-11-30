package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/model/EditableProfileField;", C4Constants.LogDomain.DEFAULT, "key", C4Constants.LogDomain.DEFAULT, "value", EditableProfileField.KEY_REQUIRED, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/Object;Z)V", "getKey", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "getRequired", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class EditableProfileField {

    @NotNull
    private static final String KEY_DATA = "data";

    @NotNull
    private static final String KEY_REQUIRED = "required";

    @NotNull
    private final String key;
    private final boolean required;

    @Nullable
    private final Object value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/id/android/model/EditableProfileField$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "KEY_DATA", C4Constants.LogDomain.DEFAULT, "KEY_REQUIRED", "fromCanonicalJson", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/EditableProfileField;", "canonicalJson", C4Constants.LogDomain.DEFAULT, "fromCanonicalJson$IdentitySDK_release", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nEditableProfileField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditableProfileField.kt\ncom/disney/id/android/model/EditableProfileField$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1617#2,9:38\n1869#2:47\n1870#2:49\n1626#2:50\n1#3:48\n*S KotlinDebug\n*F\n+ 1 EditableProfileField.kt\ncom/disney/id/android/model/EditableProfileField$Companion\n*L\n20#1:38,9\n20#1:47\n20#1:49\n20#1:50\n20#1:48\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<EditableProfileField> fromCanonicalJson$IdentitySDK_release(@NotNull Map<String, ? extends Object> canonicalJson) {
            EditableProfileField editableProfileField;
            Intrinsics.checkNotNullParameter(canonicalJson, "canonicalJson");
            Object obj = canonicalJson.get("data");
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                return CollectionsKt.emptyList();
            }
            Object obj2 = canonicalJson.get(EditableProfileField.KEY_REQUIRED);
            Map mapEmptyMap = obj2 instanceof Map ? (Map) obj2 : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Set setKeySet = map.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : setKeySet) {
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null) {
                    editableProfileField = null;
                } else {
                    Object obj4 = map.get(str);
                    Object obj5 = mapEmptyMap.get(str);
                    Boolean bool = obj5 instanceof Boolean ? (Boolean) obj5 : null;
                    editableProfileField = new EditableProfileField(str, obj4, bool != null ? bool.booleanValue() : false);
                }
                if (editableProfileField != null) {
                    arrayList.add(editableProfileField);
                }
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public EditableProfileField(@NotNull String str, @Nullable Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.key = str;
        this.value = obj;
        this.required = z;
    }

    public static /* synthetic */ EditableProfileField copy$default(EditableProfileField editableProfileField, String str, Object obj, boolean z, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = editableProfileField.key;
        }
        if ((i & 2) != 0) {
            obj = editableProfileField.value;
        }
        if ((i & 4) != 0) {
            z = editableProfileField.required;
        }
        return editableProfileField.copy(str, obj, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    @NotNull
    public final EditableProfileField copy(@NotNull String key, @Nullable Object value, boolean required) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new EditableProfileField(key, value, required);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditableProfileField)) {
            return false;
        }
        EditableProfileField editableProfileField = (EditableProfileField) other;
        return Intrinsics.areEqual(this.key, editableProfileField.key) && Intrinsics.areEqual(this.value, editableProfileField.value) && this.required == editableProfileField.required;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final boolean getRequired() {
        return this.required;
    }

    @Nullable
    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        Object obj = this.value;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + Boolean.hashCode(this.required);
    }

    @NotNull
    public String toString() {
        return "EditableProfileField(key=" + this.key + ", value=" + this.value + ", required=" + this.required + ")";
    }
}
