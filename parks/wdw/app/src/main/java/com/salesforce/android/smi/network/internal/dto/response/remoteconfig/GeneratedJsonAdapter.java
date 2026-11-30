package com.salesforce.android.smi.network.internal.dto.response.remoteconfig;

import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListConfiguration;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfigurationJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010 \u001a\u00020\nH\u0016J\u0010\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020#H\u0016J\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfigurationJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "deploymentTypeAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/DeploymentType;", "listOfPreChatConfigurationAdapter", "", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/PreChatConfiguration;", "nullableChoiceListConfigurationAdapter", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "nullableTermsAndConditionsAdapter", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "attachmentConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "transcriptConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "fallbackMessageConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/FallbackMessageConfiguration;", "messagingChannelConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/MessagingChannelConfiguration;", "longAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<RemoteConfiguration> {

    @NotNull
    private final JsonAdapter<AttachmentConfiguration> attachmentConfigurationAdapter;

    @Nullable
    private volatile Constructor<RemoteConfiguration> constructorRef;

    @NotNull
    private final JsonAdapter<DeploymentType> deploymentTypeAdapter;

    @NotNull
    private final JsonAdapter<FallbackMessageConfiguration> fallbackMessageConfigurationAdapter;

    @NotNull
    private final JsonAdapter<List<PreChatConfiguration>> listOfPreChatConfigurationAdapter;

    @NotNull
    private final JsonAdapter<Long> longAdapter;

    @NotNull
    private final JsonAdapter<MessagingChannelConfiguration> messagingChannelConfigurationAdapter;

    @NotNull
    private final JsonAdapter<ChoiceListConfiguration> nullableChoiceListConfigurationAdapter;

    @NotNull
    private final JsonAdapter<TermsAndConditions> nullableTermsAndConditionsAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    @NotNull
    private final JsonAdapter<TranscriptConfiguration> transcriptConfigurationAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of(new String[]{"name", "deploymentType", "forms", "choiceListConfig", "termsAndConditions", "attachments", "transcript", "fallbackMessage", "messagingChannel", "timestamp"});
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, SetsKt.emptySet(), "name");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<DeploymentType> jsonAdapterAdapter2 = moshi.adapter(DeploymentType.class, SetsKt.emptySet(), "deploymentType");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.deploymentTypeAdapter = jsonAdapterAdapter2;
        JsonAdapter<List<PreChatConfiguration>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(List.class, new Type[]{PreChatConfiguration.class}), SetsKt.emptySet(), "forms");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.listOfPreChatConfigurationAdapter = jsonAdapterAdapter3;
        JsonAdapter<ChoiceListConfiguration> jsonAdapterAdapter4 = moshi.adapter(ChoiceListConfiguration.class, SetsKt.emptySet(), "choiceListConfiguration");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "adapter(...)");
        this.nullableChoiceListConfigurationAdapter = jsonAdapterAdapter4;
        JsonAdapter<TermsAndConditions> jsonAdapterAdapter5 = moshi.adapter(TermsAndConditions.class, SetsKt.emptySet(), "termsAndConditions");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "adapter(...)");
        this.nullableTermsAndConditionsAdapter = jsonAdapterAdapter5;
        JsonAdapter<AttachmentConfiguration> jsonAdapterAdapter6 = moshi.adapter(AttachmentConfiguration.class, SetsKt.emptySet(), "attachments");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "adapter(...)");
        this.attachmentConfigurationAdapter = jsonAdapterAdapter6;
        JsonAdapter<TranscriptConfiguration> jsonAdapterAdapter7 = moshi.adapter(TranscriptConfiguration.class, SetsKt.emptySet(), "transcript");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "adapter(...)");
        this.transcriptConfigurationAdapter = jsonAdapterAdapter7;
        JsonAdapter<FallbackMessageConfiguration> jsonAdapterAdapter8 = moshi.adapter(FallbackMessageConfiguration.class, SetsKt.emptySet(), "fallbackMessage");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter8, "adapter(...)");
        this.fallbackMessageConfigurationAdapter = jsonAdapterAdapter8;
        JsonAdapter<MessagingChannelConfiguration> jsonAdapterAdapter9 = moshi.adapter(MessagingChannelConfiguration.class, SetsKt.emptySet(), "messagingChannel");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter9, "adapter(...)");
        this.messagingChannelConfigurationAdapter = jsonAdapterAdapter9;
        JsonAdapter<Long> jsonAdapterAdapter10 = moshi.adapter(Long.TYPE, SetsKt.emptySet(), "timestamp");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter10, "adapter(...)");
        this.longAdapter = jsonAdapterAdapter10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(41);
        sb.append("GeneratedJsonAdapter(");
        sb.append("RemoteConfiguration");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.JsonDataException */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public RemoteConfiguration m360fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, JsonDataException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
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
            if (!reader.hasNext()) {
                List list2 = list;
                reader.endObject();
                if (i == -993) {
                    if (str == null) {
                        JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("name", "name", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(...)");
                        throw jsonDataExceptionMissingProperty;
                    }
                    if (deploymentType2 == null) {
                        JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("deploymentType", "deploymentType", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(...)");
                        throw jsonDataExceptionMissingProperty2;
                    }
                    if (list2 == null) {
                        JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("forms", "forms", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(...)");
                        throw jsonDataExceptionMissingProperty3;
                    }
                    Intrinsics.checkNotNull(attachmentConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration");
                    Intrinsics.checkNotNull(transcriptConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.TranscriptConfiguration");
                    Intrinsics.checkNotNull(fallbackMessageConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FallbackMessageConfiguration");
                    Intrinsics.checkNotNull(messagingChannelConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.MessagingChannelConfiguration");
                    return new RemoteConfiguration(str, deploymentType2, list2, choiceListConfiguration, termsAndConditions, attachmentConfiguration, transcriptConfiguration, fallbackMessageConfiguration, messagingChannelConfiguration, l.longValue());
                }
                Constructor<RemoteConfiguration> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    declaredConstructor = RemoteConfiguration.class.getDeclaredConstructor(String.class, DeploymentType.class, List.class, ChoiceListConfiguration.class, TermsAndConditions.class, AttachmentConfiguration.class, TranscriptConfiguration.class, FallbackMessageConfiguration.class, MessagingChannelConfiguration.class, Long.TYPE, Integer.TYPE, Util.DEFAULT_CONSTRUCTOR_MARKER);
                    this.constructorRef = declaredConstructor;
                    Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
                }
                if (str == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("name", "name", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (deploymentType2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("deploymentType", "deploymentType", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (list2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("forms", "forms", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty6;
                }
                FallbackMessageConfiguration fallbackMessageConfiguration2 = fallbackMessageConfiguration;
                RemoteConfiguration remoteConfigurationNewInstance = declaredConstructor.newInstance(str, deploymentType2, list2, choiceListConfiguration, termsAndConditions, attachmentConfiguration, transcriptConfiguration, fallbackMessageConfiguration2, messagingChannelConfiguration, l, Integer.valueOf(i), null);
                Intrinsics.checkNotNullExpressionValue(remoteConfigurationNewInstance, "newInstance(...)");
                return remoteConfigurationNewInstance;
            }
            List list3 = list;
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("name", "name", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                case 1:
                    deploymentType = (DeploymentType) this.deploymentTypeAdapter.fromJson(reader);
                    if (deploymentType == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("deploymentType", "deploymentType", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    list = list3;
                    break;
                case 2:
                    List list4 = (List) this.listOfPreChatConfigurationAdapter.fromJson(reader);
                    if (list4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("forms", "forms", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull3;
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
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("attachments", "attachments", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    i &= -33;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 6:
                    transcriptConfiguration = (TranscriptConfiguration) this.transcriptConfigurationAdapter.fromJson(reader);
                    if (transcriptConfiguration == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("transcript", "transcript", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    i &= -65;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 7:
                    fallbackMessageConfiguration = (FallbackMessageConfiguration) this.fallbackMessageConfigurationAdapter.fromJson(reader);
                    if (fallbackMessageConfiguration == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("fallbackMessage", "fallbackMessage", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    i &= -129;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 8:
                    messagingChannelConfiguration = (MessagingChannelConfiguration) this.messagingChannelConfigurationAdapter.fromJson(reader);
                    if (messagingChannelConfiguration == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("messagingChannel", "messagingChannel", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    i &= -257;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                    l = (Long) this.longAdapter.fromJson(reader);
                    if (l == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull("timestamp", "timestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull8;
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

    public void toJson(@NotNull JsonWriter writer, @Nullable RemoteConfiguration value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("name");
        this.stringAdapter.toJson(writer, value_.getName());
        writer.name("deploymentType");
        this.deploymentTypeAdapter.toJson(writer, value_.getDeploymentType());
        writer.name("forms");
        this.listOfPreChatConfigurationAdapter.toJson(writer, value_.getForms());
        writer.name("choiceListConfig");
        this.nullableChoiceListConfigurationAdapter.toJson(writer, value_.getChoiceListConfiguration());
        writer.name("termsAndConditions");
        this.nullableTermsAndConditionsAdapter.toJson(writer, value_.getTermsAndConditions());
        writer.name("attachments");
        this.attachmentConfigurationAdapter.toJson(writer, value_.getAttachments());
        writer.name("transcript");
        this.transcriptConfigurationAdapter.toJson(writer, value_.getTranscript());
        writer.name("fallbackMessage");
        this.fallbackMessageConfigurationAdapter.toJson(writer, value_.getFallbackMessage());
        writer.name("messagingChannel");
        this.messagingChannelConfigurationAdapter.toJson(writer, value_.getMessagingChannel());
        writer.name("timestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTimestamp()));
        writer.endObject();
    }
}
