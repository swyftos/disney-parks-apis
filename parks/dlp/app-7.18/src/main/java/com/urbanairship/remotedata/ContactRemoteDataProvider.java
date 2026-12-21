package com.urbanairship.remotedata;

import android.content.Context;
import android.net.Uri;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.contacts.Contact;
import com.urbanairship.contacts.ContactIdUpdate;
import com.urbanairship.contacts.StableContactInfo;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestResult;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J.\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/urbanairship/remotedata/ContactRemoteDataProvider;", "Lcom/urbanairship/remotedata/RemoteDataProvider;", "context", "Landroid/content/Context;", "preferenceDataStore", "Lcom/urbanairship/PreferenceDataStore;", "config", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "contact", "Lcom/urbanairship/contacts/Contact;", "apiClient", "Lcom/urbanairship/remotedata/RemoteDataApiClient;", "urlFactory", "Lcom/urbanairship/remotedata/RemoteDataUrlFactory;", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/contacts/Contact;Lcom/urbanairship/remotedata/RemoteDataApiClient;Lcom/urbanairship/remotedata/RemoteDataUrlFactory;)V", "createUrl", "Landroid/net/Uri;", "contactId", "", "locale", "Ljava/util/Locale;", "randomValue", "", "fetchRemoteData", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/remotedata/RemoteDataApiClient$Result;", "lastRemoteDataInfo", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "(Ljava/util/Locale;ILcom/urbanairship/remotedata/RemoteDataInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isRemoteDataInfoUpToDate", "", "remoteDataInfo", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactRemoteDataProvider extends RemoteDataProvider {
    private final RemoteDataApiClient apiClient;
    private final Contact contact;
    private final RemoteDataUrlFactory urlFactory;

    /* JADX INFO: renamed from: com.urbanairship.remotedata.ContactRemoteDataProvider$fetchRemoteData$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ContactRemoteDataProvider.this.fetchRemoteData(null, 0, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactRemoteDataProvider(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig config, @NotNull Contact contact, @NotNull RemoteDataApiClient apiClient, @NotNull RemoteDataUrlFactory urlFactory) {
        super(RemoteDataSource.CONTACT, new RemoteDataStore(context, config.getConfigOptions().appKey, "ua_remotedata_contact.db"), preferenceDataStore, false, null, 16, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preferenceDataStore, "preferenceDataStore");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(urlFactory, "urlFactory");
        this.contact = contact;
        this.apiClient = apiClient;
        this.urlFactory = urlFactory;
    }

    @Override // com.urbanairship.remotedata.RemoteDataProvider
    public boolean isRemoteDataInfoUpToDate(@NotNull RemoteDataInfo remoteDataInfo, @NotNull Locale locale, int randomValue) {
        ContactIdUpdate currentContactIdUpdate$urbanairship_core_release;
        Uri uriCreateUrl;
        Intrinsics.checkNotNullParameter(remoteDataInfo, "remoteDataInfo");
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (remoteDataInfo.getSource() == RemoteDataSource.CONTACT && (currentContactIdUpdate$urbanairship_core_release = this.contact.getCurrentContactIdUpdate$urbanairship_core_release()) != null && currentContactIdUpdate$urbanairship_core_release.isStable() && Intrinsics.areEqual(currentContactIdUpdate$urbanairship_core_release.getContactId(), remoteDataInfo.getContactId()) && (uriCreateUrl = createUrl(currentContactIdUpdate$urbanairship_core_release.getContactId(), locale, randomValue)) != null) {
            return Intrinsics.areEqual(uriCreateUrl.toString(), remoteDataInfo.getUrl());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.urbanairship.remotedata.RemoteDataProvider
    @Nullable
    public Object fetchRemoteData(@NotNull Locale locale, int i, @Nullable RemoteDataInfo remoteDataInfo, @NotNull Continuation<? super RequestResult<RemoteDataApiClient.Result>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objStableContactInfo$urbanairship_core_release = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i = anonymousClass2.I$0;
                remoteDataInfo = (RemoteDataInfo) anonymousClass2.L$2;
                locale = (Locale) anonymousClass2.L$1;
                this = (ContactRemoteDataProvider) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objStableContactInfo$urbanairship_core_release);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objStableContactInfo$urbanairship_core_release);
            }
        }
        ResultKt.throwOnFailure(objStableContactInfo$urbanairship_core_release);
        Contact contact = this.contact;
        anonymousClass2.L$0 = this;
        anonymousClass2.L$1 = locale;
        anonymousClass2.L$2 = remoteDataInfo;
        anonymousClass2.I$0 = i;
        anonymousClass2.label = 1;
        objStableContactInfo$urbanairship_core_release = contact.stableContactInfo$urbanairship_core_release(anonymousClass2);
        if (objStableContactInfo$urbanairship_core_release == coroutine_suspended) {
            return coroutine_suspended;
        }
        final String contactId = ((StableContactInfo) objStableContactInfo$urbanairship_core_release).getContactId();
        final Uri uriCreateUrl = this.createUrl(contactId, locale, i);
        String lastModified = Intrinsics.areEqual(remoteDataInfo != null ? remoteDataInfo.getUrl() : null, String.valueOf(uriCreateUrl)) ? remoteDataInfo.getLastModified() : null;
        RemoteDataApiClient remoteDataApiClient = this.apiClient;
        RequestAuth.ContactTokenAuth contactTokenAuth = new RequestAuth.ContactTokenAuth(contactId);
        Function1<? super String, RemoteDataInfo> function1 = new Function1() { // from class: com.urbanairship.remotedata.ContactRemoteDataProvider.fetchRemoteData.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final RemoteDataInfo invoke(String str) {
                return new RemoteDataInfo(String.valueOf(uriCreateUrl), str, RemoteDataSource.CONTACT, contactId);
            }
        };
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.L$2 = null;
        anonymousClass2.label = 2;
        objStableContactInfo$urbanairship_core_release = remoteDataApiClient.fetch$urbanairship_core_release(uriCreateUrl, contactTokenAuth, lastModified, function1, anonymousClass2);
        return objStableContactInfo$urbanairship_core_release == coroutine_suspended ? coroutine_suspended : objStableContactInfo$urbanairship_core_release;
    }

    private final Uri createUrl(String contactId, Locale locale, int randomValue) {
        return this.urlFactory.createContactUrl(contactId, locale, randomValue);
    }
}
