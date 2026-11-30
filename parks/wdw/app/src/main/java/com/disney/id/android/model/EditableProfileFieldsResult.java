package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/model/EditableProfileFieldsResult;", C4Constants.LogDomain.DEFAULT, "fields", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/EditableProfileField;", "rawJson", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getFields", "()Ljava/util/List;", "getRawJson", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class EditableProfileFieldsResult {
    public static final int $stable = 8;

    @NotNull
    private final List<EditableProfileField> fields;

    @NotNull
    private final Map<String, Object> rawJson;

    public EditableProfileFieldsResult(@NotNull List<EditableProfileField> list, @NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(list, "fields");
        Intrinsics.checkNotNullParameter(map, "rawJson");
        this.fields = list;
        this.rawJson = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EditableProfileFieldsResult copy$default(EditableProfileFieldsResult editableProfileFieldsResult, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = editableProfileFieldsResult.fields;
        }
        if ((i & 2) != 0) {
            map = editableProfileFieldsResult.rawJson;
        }
        return editableProfileFieldsResult.copy(list, map);
    }

    @NotNull
    public final List<EditableProfileField> component1() {
        return this.fields;
    }

    @NotNull
    public final Map<String, Object> component2() {
        return this.rawJson;
    }

    @NotNull
    public final EditableProfileFieldsResult copy(@NotNull List<EditableProfileField> fields, @NotNull Map<String, ? extends Object> rawJson) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        return new EditableProfileFieldsResult(fields, rawJson);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditableProfileFieldsResult)) {
            return false;
        }
        EditableProfileFieldsResult editableProfileFieldsResult = (EditableProfileFieldsResult) other;
        return Intrinsics.areEqual(this.fields, editableProfileFieldsResult.fields) && Intrinsics.areEqual(this.rawJson, editableProfileFieldsResult.rawJson);
    }

    @NotNull
    public final List<EditableProfileField> getFields() {
        return this.fields;
    }

    @NotNull
    public final Map<String, Object> getRawJson() {
        return this.rawJson;
    }

    public int hashCode() {
        return (this.fields.hashCode() * 31) + this.rawJson.hashCode();
    }

    @NotNull
    public String toString() {
        return "EditableProfileFieldsResult(fields=" + this.fields + ", rawJson=" + this.rawJson + ")";
    }
}
