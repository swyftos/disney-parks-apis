package com.salesforce.android.smi.network.internal.dto.response.remoteconfig;

import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListConfiguration;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfigurationJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0018R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0018R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0018R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0018R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0018R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfigurationJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/DeploymentType;", "deploymentTypeAdapter", "", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/PreChatConfiguration;", "listOfPreChatConfigurationAdapter", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "nullableChoiceListConfigurationAdapter", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "nullableTermsAndConditionsAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "attachmentConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "transcriptConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/FallbackMessageConfiguration;", "fallbackMessageConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/MessagingChannelConfiguration;", "messagingChannelConfigurationAdapter", "", "longAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<RemoteConfiguration> {
    private final JsonAdapter<AttachmentConfiguration> attachmentConfigurationAdapter;
    private volatile Constructor<RemoteConfiguration> constructorRef;
    private final JsonAdapter<DeploymentType> deploymentTypeAdapter;
    private final JsonAdapter<FallbackMessageConfiguration> fallbackMessageConfigurationAdapter;
    private final JsonAdapter<List<PreChatConfiguration>> listOfPreChatConfigurationAdapter;
    private final JsonAdapter<Long> longAdapter;
    private final JsonAdapter<MessagingChannelConfiguration> messagingChannelConfigurationAdapter;
    private final JsonAdapter<ChoiceListConfiguration> nullableChoiceListConfigurationAdapter;
    private final JsonAdapter<TermsAndConditions> nullableTermsAndConditionsAdapter;
    private final i.a options;
    private final JsonAdapter<String> stringAdapter;
    private final JsonAdapter<TranscriptConfiguration> transcriptConfigurationAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"name", "deploymentType", "forms", "choiceListConfig", "termsAndConditions", "attachments", "transcript", "fallbackMessage", "messagingChannel", "timestamp"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<String> jsonAdapterF = qVar.f(String.class, SetsKt.emptySet(), "name");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.stringAdapter = jsonAdapterF;
        JsonAdapter<DeploymentType> jsonAdapterF2 = qVar.f(DeploymentType.class, SetsKt.emptySet(), "deploymentType");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.deploymentTypeAdapter = jsonAdapterF2;
        JsonAdapter<List<PreChatConfiguration>> jsonAdapterF3 = qVar.f(s.j(List.class, new Type[]{PreChatConfiguration.class}), SetsKt.emptySet(), "forms");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.listOfPreChatConfigurationAdapter = jsonAdapterF3;
        JsonAdapter<ChoiceListConfiguration> jsonAdapterF4 = qVar.f(ChoiceListConfiguration.class, SetsKt.emptySet(), "choiceListConfiguration");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF4, "adapter(...)");
        this.nullableChoiceListConfigurationAdapter = jsonAdapterF4;
        JsonAdapter<TermsAndConditions> jsonAdapterF5 = qVar.f(TermsAndConditions.class, SetsKt.emptySet(), "termsAndConditions");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF5, "adapter(...)");
        this.nullableTermsAndConditionsAdapter = jsonAdapterF5;
        JsonAdapter<AttachmentConfiguration> jsonAdapterF6 = qVar.f(AttachmentConfiguration.class, SetsKt.emptySet(), "attachments");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF6, "adapter(...)");
        this.attachmentConfigurationAdapter = jsonAdapterF6;
        JsonAdapter<TranscriptConfiguration> jsonAdapterF7 = qVar.f(TranscriptConfiguration.class, SetsKt.emptySet(), "transcript");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF7, "adapter(...)");
        this.transcriptConfigurationAdapter = jsonAdapterF7;
        JsonAdapter<FallbackMessageConfiguration> jsonAdapterF8 = qVar.f(FallbackMessageConfiguration.class, SetsKt.emptySet(), "fallbackMessage");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF8, "adapter(...)");
        this.fallbackMessageConfigurationAdapter = jsonAdapterF8;
        JsonAdapter<MessagingChannelConfiguration> jsonAdapterF9 = qVar.f(MessagingChannelConfiguration.class, SetsKt.emptySet(), "messagingChannel");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF9, "adapter(...)");
        this.messagingChannelConfigurationAdapter = jsonAdapterF9;
        JsonAdapter<Long> jsonAdapterF10 = qVar.f(Long.TYPE, SetsKt.emptySet(), "timestamp");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF10, "adapter(...)");
        this.longAdapter = jsonAdapterF10;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(41);
        sb.append("GeneratedJsonAdapter(");
        sb.append("RemoteConfiguration");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public RemoteConfiguration m118fromJson(i reader) throws f, IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        List list = null;
        Long l = 0L;
        DeploymentType deploymentType = null;
        String str = null;
        AttachmentConfiguration attachmentConfiguration = null;
        TranscriptConfiguration transcriptConfiguration = null;
        FallbackMessageConfiguration fallbackMessageConfiguration = null;
        TermsAndConditions termsAndConditions = null;
        MessagingChannelConfiguration messagingChannelConfiguration = null;
        int i = -1;
        ChoiceListConfiguration choiceListConfiguration = null;
        while (true) {
            DeploymentType deploymentType2 = deploymentType;
            if (!reader.l()) {
                List list2 = list;
                reader.i();
                if (i == -993) {
                    if (str == null) {
                        f fVarO = a.o("name", "name", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
                        throw fVarO;
                    }
                    if (deploymentType2 == null) {
                        f fVarO2 = a.o("deploymentType", "deploymentType", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
                        throw fVarO2;
                    }
                    if (list2 == null) {
                        f fVarO3 = a.o("forms", "forms", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarO3, "missingProperty(...)");
                        throw fVarO3;
                    }
                    Intrinsics.checkNotNull(attachmentConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration");
                    Intrinsics.checkNotNull(transcriptConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.TranscriptConfiguration");
                    Intrinsics.checkNotNull(fallbackMessageConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FallbackMessageConfiguration");
                    Intrinsics.checkNotNull(messagingChannelConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.MessagingChannelConfiguration");
                    return new RemoteConfiguration(str, deploymentType2, list2, choiceListConfiguration, termsAndConditions, attachmentConfiguration, transcriptConfiguration, fallbackMessageConfiguration, messagingChannelConfiguration, l.longValue());
                }
                Constructor<RemoteConfiguration> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    declaredConstructor = RemoteConfiguration.class.getDeclaredConstructor(String.class, DeploymentType.class, List.class, ChoiceListConfiguration.class, TermsAndConditions.class, AttachmentConfiguration.class, TranscriptConfiguration.class, FallbackMessageConfiguration.class, MessagingChannelConfiguration.class, Long.TYPE, Integer.TYPE, a.c);
                    this.constructorRef = declaredConstructor;
                    Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
                }
                if (str == null) {
                    f fVarO4 = a.o("name", "name", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO4, "missingProperty(...)");
                    throw fVarO4;
                }
                if (deploymentType2 == null) {
                    f fVarO5 = a.o("deploymentType", "deploymentType", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO5, "missingProperty(...)");
                    throw fVarO5;
                }
                if (list2 == null) {
                    f fVarO6 = a.o("forms", "forms", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarO6, "missingProperty(...)");
                    throw fVarO6;
                }
                FallbackMessageConfiguration fallbackMessageConfiguration2 = fallbackMessageConfiguration;
                RemoteConfiguration remoteConfigurationNewInstance = declaredConstructor.newInstance(str, deploymentType2, list2, choiceListConfiguration, termsAndConditions, attachmentConfiguration, transcriptConfiguration, fallbackMessageConfiguration2, messagingChannelConfiguration, l, Integer.valueOf(i), null);
                Intrinsics.checkNotNullExpressionValue(remoteConfigurationNewInstance, "newInstance(...)");
                return remoteConfigurationNewInstance;
            }
            List list3 = list;
            switch (reader.X(this.options)) {
                case -1:
                    reader.i0();
                    reader.j0();
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        f fVarX = a.x("name", "name", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                        throw fVarX;
                    }
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                case 1:
                    deploymentType = (DeploymentType) this.deploymentTypeAdapter.fromJson(reader);
                    if (deploymentType == null) {
                        f fVarX2 = a.x("deploymentType", "deploymentType", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                        throw fVarX2;
                    }
                    list = list3;
                    break;
                case 2:
                    List list4 = (List) this.listOfPreChatConfigurationAdapter.fromJson(reader);
                    if (list4 == null) {
                        f fVarX3 = a.x("forms", "forms", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX3, "unexpectedNull(...)");
                        throw fVarX3;
                    }
                    list = list4;
                    deploymentType = deploymentType2;
                    break;
                    break;
                case 3:
                    choiceListConfiguration = (ChoiceListConfiguration) this.nullableChoiceListConfigurationAdapter.fromJson(reader);
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                case 4:
                    termsAndConditions = (TermsAndConditions) this.nullableTermsAndConditionsAdapter.fromJson(reader);
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                case 5:
                    attachmentConfiguration = (AttachmentConfiguration) this.attachmentConfigurationAdapter.fromJson(reader);
                    if (attachmentConfiguration == null) {
                        f fVarX4 = a.x("attachments", "attachments", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX4, "unexpectedNull(...)");
                        throw fVarX4;
                    }
                    i &= -33;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 6:
                    transcriptConfiguration = (TranscriptConfiguration) this.transcriptConfigurationAdapter.fromJson(reader);
                    if (transcriptConfiguration == null) {
                        f fVarX5 = a.x("transcript", "transcript", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX5, "unexpectedNull(...)");
                        throw fVarX5;
                    }
                    i &= -65;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 7:
                    fallbackMessageConfiguration = (FallbackMessageConfiguration) this.fallbackMessageConfigurationAdapter.fromJson(reader);
                    if (fallbackMessageConfiguration == null) {
                        f fVarX6 = a.x("fallbackMessage", "fallbackMessage", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX6, "unexpectedNull(...)");
                        throw fVarX6;
                    }
                    i &= -129;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 8:
                    messagingChannelConfiguration = (MessagingChannelConfiguration) this.messagingChannelConfigurationAdapter.fromJson(reader);
                    if (messagingChannelConfiguration == null) {
                        f fVarX7 = a.x("messagingChannel", "messagingChannel", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX7, "unexpectedNull(...)");
                        throw fVarX7;
                    }
                    i &= -257;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 9:
                    l = (Long) this.longAdapter.fromJson(reader);
                    if (l == null) {
                        f fVarX8 = a.x("timestamp", "timestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(fVarX8, "unexpectedNull(...)");
                        throw fVarX8;
                    }
                    i &= -513;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                default:
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
            }
        }
    }

    public void toJson(o writer, RemoteConfiguration value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("name");
        this.stringAdapter.toJson(writer, value_.getName());
        writer.B("deploymentType");
        this.deploymentTypeAdapter.toJson(writer, value_.getDeploymentType());
        writer.B("forms");
        this.listOfPreChatConfigurationAdapter.toJson(writer, value_.getForms());
        writer.B("choiceListConfig");
        this.nullableChoiceListConfigurationAdapter.toJson(writer, value_.getChoiceListConfiguration());
        writer.B("termsAndConditions");
        this.nullableTermsAndConditionsAdapter.toJson(writer, value_.getTermsAndConditions());
        writer.B("attachments");
        this.attachmentConfigurationAdapter.toJson(writer, value_.getAttachments());
        writer.B("transcript");
        this.transcriptConfigurationAdapter.toJson(writer, value_.getTranscript());
        writer.B("fallbackMessage");
        this.fallbackMessageConfigurationAdapter.toJson(writer, value_.getFallbackMessage());
        writer.B("messagingChannel");
        this.messagingChannelConfigurationAdapter.toJson(writer, value_.getMessagingChannel());
        writer.B("timestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTimestamp()));
        writer.q();
    }
}
