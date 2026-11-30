package com.salesforce.android.smi.network.internal.dto.response.remoteconfig;

import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListConfiguration;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import com.squareup.moshi.z;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfigurationJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0018R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0018R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0018R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0018R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0018R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfigurationJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "stringAdapter", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/DeploymentType;", "deploymentTypeAdapter", "", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/PreChatConfiguration;", "listOfPreChatConfigurationAdapter", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "nullableChoiceListConfigurationAdapter", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "nullableTermsAndConditionsAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "attachmentConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "transcriptConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/FallbackMessageConfiguration;", "fallbackMessageConfigurationAdapter", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/MessagingChannelConfiguration;", "messagingChannelConfigurationAdapter", "", "longAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<RemoteConfiguration> {

    @NotNull
    private final h<AttachmentConfiguration> attachmentConfigurationAdapter;

    @Nullable
    private volatile Constructor<RemoteConfiguration> constructorRef;

    @NotNull
    private final h<DeploymentType> deploymentTypeAdapter;

    @NotNull
    private final h<FallbackMessageConfiguration> fallbackMessageConfigurationAdapter;

    @NotNull
    private final h<List<PreChatConfiguration>> listOfPreChatConfigurationAdapter;

    @NotNull
    private final h<Long> longAdapter;

    @NotNull
    private final h<MessagingChannelConfiguration> messagingChannelConfigurationAdapter;

    @NotNull
    private final h<ChoiceListConfiguration> nullableChoiceListConfigurationAdapter;

    @NotNull
    private final h<TermsAndConditions> nullableTermsAndConditionsAdapter;

    @NotNull
    private final m.a options;

    @NotNull
    private final h<String> stringAdapter;

    @NotNull
    private final h<TranscriptConfiguration> transcriptConfigurationAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"name", "deploymentType", "forms", "choiceListConfig", "termsAndConditions", "attachments", "transcript", "fallbackMessage", "messagingChannel", "timestamp"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<String> hVarF = vVar.f(String.class, SetsKt.emptySet(), "name");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.stringAdapter = hVarF;
        h<DeploymentType> hVarF2 = vVar.f(DeploymentType.class, SetsKt.emptySet(), "deploymentType");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.deploymentTypeAdapter = hVarF2;
        h<List<PreChatConfiguration>> hVarF3 = vVar.f(z.j(List.class, new Type[]{PreChatConfiguration.class}), SetsKt.emptySet(), "forms");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.listOfPreChatConfigurationAdapter = hVarF3;
        h<ChoiceListConfiguration> hVarF4 = vVar.f(ChoiceListConfiguration.class, SetsKt.emptySet(), "choiceListConfiguration");
        Intrinsics.checkNotNullExpressionValue(hVarF4, "adapter(...)");
        this.nullableChoiceListConfigurationAdapter = hVarF4;
        h<TermsAndConditions> hVarF5 = vVar.f(TermsAndConditions.class, SetsKt.emptySet(), "termsAndConditions");
        Intrinsics.checkNotNullExpressionValue(hVarF5, "adapter(...)");
        this.nullableTermsAndConditionsAdapter = hVarF5;
        h<AttachmentConfiguration> hVarF6 = vVar.f(AttachmentConfiguration.class, SetsKt.emptySet(), "attachments");
        Intrinsics.checkNotNullExpressionValue(hVarF6, "adapter(...)");
        this.attachmentConfigurationAdapter = hVarF6;
        h<TranscriptConfiguration> hVarF7 = vVar.f(TranscriptConfiguration.class, SetsKt.emptySet(), "transcript");
        Intrinsics.checkNotNullExpressionValue(hVarF7, "adapter(...)");
        this.transcriptConfigurationAdapter = hVarF7;
        h<FallbackMessageConfiguration> hVarF8 = vVar.f(FallbackMessageConfiguration.class, SetsKt.emptySet(), "fallbackMessage");
        Intrinsics.checkNotNullExpressionValue(hVarF8, "adapter(...)");
        this.fallbackMessageConfigurationAdapter = hVarF8;
        h<MessagingChannelConfiguration> hVarF9 = vVar.f(MessagingChannelConfiguration.class, SetsKt.emptySet(), "messagingChannel");
        Intrinsics.checkNotNullExpressionValue(hVarF9, "adapter(...)");
        this.messagingChannelConfigurationAdapter = hVarF9;
        h<Long> hVarF10 = vVar.f(Long.TYPE, SetsKt.emptySet(), "timestamp");
        Intrinsics.checkNotNullExpressionValue(hVarF10, "adapter(...)");
        this.longAdapter = hVarF10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(41);
        sb.append("GeneratedJsonAdapter(");
        sb.append("RemoteConfiguration");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public RemoteConfiguration m361fromJson(@NotNull m reader) throws IllegalAccessException, j, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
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
            if (!reader.D()) {
                List list2 = list;
                reader.u();
                if (i == -993) {
                    if (str == null) {
                        j jVarO = c.o("name", "name", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
                        throw jVarO;
                    }
                    if (deploymentType2 == null) {
                        j jVarO2 = c.o("deploymentType", "deploymentType", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
                        throw jVarO2;
                    }
                    if (list2 == null) {
                        j jVarO3 = c.o("forms", "forms", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarO3, "missingProperty(...)");
                        throw jVarO3;
                    }
                    Intrinsics.checkNotNull(attachmentConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration");
                    Intrinsics.checkNotNull(transcriptConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.TranscriptConfiguration");
                    Intrinsics.checkNotNull(fallbackMessageConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FallbackMessageConfiguration");
                    Intrinsics.checkNotNull(messagingChannelConfiguration, "null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.MessagingChannelConfiguration");
                    return new RemoteConfiguration(str, deploymentType2, list2, choiceListConfiguration, termsAndConditions, attachmentConfiguration, transcriptConfiguration, fallbackMessageConfiguration, messagingChannelConfiguration, l.longValue());
                }
                Constructor<RemoteConfiguration> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    declaredConstructor = RemoteConfiguration.class.getDeclaredConstructor(String.class, DeploymentType.class, List.class, ChoiceListConfiguration.class, TermsAndConditions.class, AttachmentConfiguration.class, TranscriptConfiguration.class, FallbackMessageConfiguration.class, MessagingChannelConfiguration.class, Long.TYPE, Integer.TYPE, c.c);
                    this.constructorRef = declaredConstructor;
                    Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
                }
                if (str == null) {
                    j jVarO4 = c.o("name", "name", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO4, "missingProperty(...)");
                    throw jVarO4;
                }
                if (deploymentType2 == null) {
                    j jVarO5 = c.o("deploymentType", "deploymentType", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO5, "missingProperty(...)");
                    throw jVarO5;
                }
                if (list2 == null) {
                    j jVarO6 = c.o("forms", "forms", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarO6, "missingProperty(...)");
                    throw jVarO6;
                }
                FallbackMessageConfiguration fallbackMessageConfiguration2 = fallbackMessageConfiguration;
                RemoteConfiguration remoteConfigurationNewInstance = declaredConstructor.newInstance(str, deploymentType2, list2, choiceListConfiguration, termsAndConditions, attachmentConfiguration, transcriptConfiguration, fallbackMessageConfiguration2, messagingChannelConfiguration, l, Integer.valueOf(i), null);
                Intrinsics.checkNotNullExpressionValue(remoteConfigurationNewInstance, "newInstance(...)");
                return remoteConfigurationNewInstance;
            }
            List list3 = list;
            switch (reader.k0(this.options)) {
                case -1:
                    reader.r0();
                    reader.v0();
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(reader);
                    if (str == null) {
                        j jVarX = c.x("name", "name", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                        throw jVarX;
                    }
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                case 1:
                    deploymentType = (DeploymentType) this.deploymentTypeAdapter.fromJson(reader);
                    if (deploymentType == null) {
                        j jVarX2 = c.x("deploymentType", "deploymentType", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                        throw jVarX2;
                    }
                    list = list3;
                    break;
                case 2:
                    List list4 = (List) this.listOfPreChatConfigurationAdapter.fromJson(reader);
                    if (list4 == null) {
                        j jVarX3 = c.x("forms", "forms", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX3, "unexpectedNull(...)");
                        throw jVarX3;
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
                        j jVarX4 = c.x("attachments", "attachments", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX4, "unexpectedNull(...)");
                        throw jVarX4;
                    }
                    i &= -33;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 6:
                    transcriptConfiguration = (TranscriptConfiguration) this.transcriptConfigurationAdapter.fromJson(reader);
                    if (transcriptConfiguration == null) {
                        j jVarX5 = c.x("transcript", "transcript", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX5, "unexpectedNull(...)");
                        throw jVarX5;
                    }
                    i &= -65;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 7:
                    fallbackMessageConfiguration = (FallbackMessageConfiguration) this.fallbackMessageConfigurationAdapter.fromJson(reader);
                    if (fallbackMessageConfiguration == null) {
                        j jVarX6 = c.x("fallbackMessage", "fallbackMessage", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX6, "unexpectedNull(...)");
                        throw jVarX6;
                    }
                    i &= -129;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 8:
                    messagingChannelConfiguration = (MessagingChannelConfiguration) this.messagingChannelConfigurationAdapter.fromJson(reader);
                    if (messagingChannelConfiguration == null) {
                        j jVarX7 = c.x("messagingChannel", "messagingChannel", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX7, "unexpectedNull(...)");
                        throw jVarX7;
                    }
                    i &= -257;
                    deploymentType = deploymentType2;
                    list = list3;
                    break;
                    break;
                case 9:
                    l = (Long) this.longAdapter.fromJson(reader);
                    if (l == null) {
                        j jVarX8 = c.x("timestamp", "timestamp", reader);
                        Intrinsics.checkNotNullExpressionValue(jVarX8, "unexpectedNull(...)");
                        throw jVarX8;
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

    public void toJson(@NotNull s writer, @Nullable RemoteConfiguration value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("name");
        this.stringAdapter.toJson(writer, value_.getName());
        writer.Q("deploymentType");
        this.deploymentTypeAdapter.toJson(writer, value_.getDeploymentType());
        writer.Q("forms");
        this.listOfPreChatConfigurationAdapter.toJson(writer, value_.getForms());
        writer.Q("choiceListConfig");
        this.nullableChoiceListConfigurationAdapter.toJson(writer, value_.getChoiceListConfiguration());
        writer.Q("termsAndConditions");
        this.nullableTermsAndConditionsAdapter.toJson(writer, value_.getTermsAndConditions());
        writer.Q("attachments");
        this.attachmentConfigurationAdapter.toJson(writer, value_.getAttachments());
        writer.Q("transcript");
        this.transcriptConfigurationAdapter.toJson(writer, value_.getTranscript());
        writer.Q("fallbackMessage");
        this.fallbackMessageConfigurationAdapter.toJson(writer, value_.getFallbackMessage());
        writer.Q("messagingChannel");
        this.messagingChannelConfigurationAdapter.toJson(writer, value_.getMessagingChannel());
        writer.Q("timestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTimestamp()));
        writer.H();
    }
}
