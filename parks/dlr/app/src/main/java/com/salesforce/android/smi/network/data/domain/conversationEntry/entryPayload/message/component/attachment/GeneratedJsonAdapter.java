package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset_UnknownAssetJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset_UnknownAssetJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$UnknownAsset;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$UnknownAsset;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$UnknownAsset;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "stringAdapter", "Lcom/squareup/moshi/h;", "nullableStringAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "nullableAttachmentUploadResultAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<FileAsset.UnknownAsset> {

    @Nullable
    private volatile Constructor<FileAsset.UnknownAsset> constructorRef;

    @NotNull
    private final h<AttachmentUploadResult> nullableAttachmentUploadResultAdapter;

    @NotNull
    private final h<String> nullableStringAdapter;

    @NotNull
    private final m.a options;

    @NotNull
    private final h<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"id", ItineraryHybridActivity.URL_PARAM, "name", "mimeType", "attachmentUploadResult", "rawMimeType"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<String> hVarF = vVar.f(String.class, SetsKt.emptySet(), "id");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.stringAdapter = hVarF;
        h<String> hVarF2 = vVar.f(String.class, SetsKt.emptySet(), ItineraryHybridActivity.URL_PARAM);
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.nullableStringAdapter = hVarF2;
        h<AttachmentUploadResult> hVarF3 = vVar.f(AttachmentUploadResult.class, SetsKt.emptySet(), "attachmentUploadResult");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.nullableAttachmentUploadResultAdapter = hVarF3;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(44);
        sb.append("GeneratedJsonAdapter(");
        sb.append("FileAsset.UnknownAsset");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public FileAsset.UnknownAsset m312fromJson(@NotNull m reader) throws IllegalAccessException, j, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        AttachmentUploadResult attachmentUploadResult = null;
        String str5 = null;
        while (reader.D()) {
            switch (reader.k0(this.options)) {
                case -1:
                    reader.r0();
                    reader.v0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        j jVarX = c.x("id", "id", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                        throw jVarX;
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
                        j jVarX2 = c.x("name", "name", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                        throw jVarX2;
                    }
                    i &= -9;
                    break;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(reader);
                    if (str4 == null) {
                        j jVarX3 = c.x("mimeType", "mimeType", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX3, "unexpectedNull(...)");
                        throw jVarX3;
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
                        j jVarX4 = c.x("rawMimeType", "rawMimeType", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX4, "unexpectedNull(...)");
                        throw jVarX4;
                    }
                    i &= -129;
                    break;
                    break;
            }
        }
        reader.u();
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
            declaredConstructor = FileAsset.UnknownAsset.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, AttachmentUploadResult.class, File.class, String.class, Integer.TYPE, c.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        FileAsset.UnknownAsset unknownAssetNewInstance = declaredConstructor.newInstance(str, null, str9, str8, str7, attachmentUploadResult3, null, str6, Integer.valueOf(i), null);
        Intrinsics.checkNotNullExpressionValue(unknownAssetNewInstance, "newInstance(...)");
        return unknownAssetNewInstance;
    }

    public void toJson(@NotNull s writer, @Nullable FileAsset.UnknownAsset value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("id");
        this.stringAdapter.toJson(writer, value_.getId());
        writer.Q(ItineraryHybridActivity.URL_PARAM);
        this.nullableStringAdapter.toJson(writer, value_.getUrl());
        writer.Q("name");
        this.stringAdapter.toJson(writer, value_.getName());
        writer.Q("mimeType");
        this.stringAdapter.toJson(writer, value_.getMimeType());
        writer.Q("attachmentUploadResult");
        this.nullableAttachmentUploadResultAdapter.toJson(writer, value_.getAttachmentUploadResult());
        writer.Q("rawMimeType");
        this.stringAdapter.toJson(writer, value_.getRawMimeType());
        writer.H();
    }
}
