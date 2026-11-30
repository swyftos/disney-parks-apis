package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset_UnknownAssetJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset_UnknownAssetJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$UnknownAsset;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$UnknownAsset;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$UnknownAsset;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "nullableStringAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "nullableAttachmentUploadResultAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<FileAsset.UnknownAsset> {
    private volatile Constructor<FileAsset.UnknownAsset> constructorRef;
    private final JsonAdapter<AttachmentUploadResult> nullableAttachmentUploadResultAdapter;
    private final JsonAdapter<String> nullableStringAdapter;
    private final i.a options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"id", "url", "name", "mimeType", "attachmentUploadResult", "rawMimeType"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<String> jsonAdapterF = qVar.f(String.class, SetsKt.emptySet(), "id");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.stringAdapter = jsonAdapterF;
        JsonAdapter<String> jsonAdapterF2 = qVar.f(String.class, SetsKt.emptySet(), "url");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterF2;
        JsonAdapter<AttachmentUploadResult> jsonAdapterF3 = qVar.f(AttachmentUploadResult.class, SetsKt.emptySet(), "attachmentUploadResult");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.nullableAttachmentUploadResultAdapter = jsonAdapterF3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(44);
        sb.append("GeneratedJsonAdapter(");
        sb.append("FileAsset.UnknownAsset");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public FileAsset.UnknownAsset m69fromJson(i reader) throws f, IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        AttachmentUploadResult attachmentUploadResult = null;
        String str5 = null;
        while (reader.l()) {
            switch (reader.X(this.options)) {
                case -1:
                    reader.i0();
                    reader.j0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        f fVarX = a.x("id", "id", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                        throw fVarX;
                    }
                    i &= -2;
                    break;
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(reader);
                    i &= -5;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(reader);
                    if (str3 == null) {
                        f fVarX2 = a.x("name", "name", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                        throw fVarX2;
                    }
                    i &= -9;
                    break;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(reader);
                    if (str4 == null) {
                        f fVarX3 = a.x("mimeType", "mimeType", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX3, "unexpectedNull(...)");
                        throw fVarX3;
                    }
                    i &= -17;
                    break;
                    break;
                case 4:
                    attachmentUploadResult = (AttachmentUploadResult) this.nullableAttachmentUploadResultAdapter.fromJson(reader);
                    i &= -33;
                    break;
                case 5:
                    str5 = (String) this.stringAdapter.fromJson(reader);
                    if (str5 == null) {
                        f fVarX4 = a.x("rawMimeType", "rawMimeType", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX4, "unexpectedNull(...)");
                        throw fVarX4;
                    }
                    i &= -129;
                    break;
                    break;
            }
        }
        reader.i();
        if (i == -190) {
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            Intrinsics.checkNotNull(str3, "null cannot be cast to non-null type kotlin.String");
            Intrinsics.checkNotNull(str4, "null cannot be cast to non-null type kotlin.String");
            Intrinsics.checkNotNull(str5, "null cannot be cast to non-null type kotlin.String");
            AttachmentUploadResult attachmentUploadResult2 = attachmentUploadResult;
            return new FileAsset.UnknownAsset(str, null, str2, str3, str4, attachmentUploadResult2, null, str5, 66, null);
        }
        AttachmentUploadResult attachmentUploadResult3 = attachmentUploadResult;
        String str6 = str5;
        String str7 = str4;
        String str8 = str3;
        String str9 = str2;
        Constructor<FileAsset.UnknownAsset> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = FileAsset.UnknownAsset.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, AttachmentUploadResult.class, File.class, String.class, Integer.TYPE, a.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        FileAsset.UnknownAsset unknownAssetNewInstance = declaredConstructor.newInstance(str, null, str9, str8, str7, attachmentUploadResult3, null, str6, Integer.valueOf(i), null);
        Intrinsics.checkNotNullExpressionValue(unknownAssetNewInstance, "newInstance(...)");
        return unknownAssetNewInstance;
    }

    public void toJson(o writer, FileAsset.UnknownAsset value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("id");
        this.stringAdapter.toJson(writer, value_.getId());
        writer.B("url");
        this.nullableStringAdapter.toJson(writer, value_.getUrl());
        writer.B("name");
        this.stringAdapter.toJson(writer, value_.getName());
        writer.B("mimeType");
        this.stringAdapter.toJson(writer, value_.getMimeType());
        writer.B("attachmentUploadResult");
        this.nullableAttachmentUploadResultAdapter.toJson(writer, value_.getAttachmentUploadResult());
        writer.B("rawMimeType");
        this.stringAdapter.toJson(writer, value_.getRawMimeType());
        writer.q();
    }
}
