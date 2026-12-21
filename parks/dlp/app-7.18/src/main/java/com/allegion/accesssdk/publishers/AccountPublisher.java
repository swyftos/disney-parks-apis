package com.allegion.accesssdk.publishers;

import com.allegion.accesssdk.interfaces.Publisher;
import com.allegion.accesssdk.interfaces.Subscriber;
import com.allegion.accesssdk.models.Account;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003R0\u0010\u0004\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0005j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006`\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/allegion/accesssdk/publishers/AccountPublisher;", "Lcom/allegion/accesssdk/interfaces/Publisher;", "Lcom/allegion/accesssdk/models/Account;", "()V", "subscribers", "Ljava/util/ArrayList;", "Lcom/allegion/accesssdk/interfaces/Subscriber;", "Lkotlin/collections/ArrayList;", "getSubscribers", "()Ljava/util/ArrayList;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AccountPublisher implements Publisher<Account> {

    @NotNull
    private final ArrayList<Subscriber<Account>> subscribers = new ArrayList<>();

    @Override // com.allegion.accesssdk.interfaces.Publisher
    public void publishUpdate(@NotNull Account account) {
        Publisher.DefaultImpls.publishUpdate(this, account);
    }

    @Override // com.allegion.accesssdk.interfaces.Publisher
    public void subscribe(@NotNull Subscriber<Account> subscriber) {
        Publisher.DefaultImpls.subscribe(this, subscriber);
    }

    @Override // com.allegion.accesssdk.interfaces.Publisher
    public void unsubscribe(@NotNull Subscriber<Account> subscriber) {
        Publisher.DefaultImpls.unsubscribe(this, subscriber);
    }

    @Override // com.allegion.accesssdk.interfaces.Publisher
    @NotNull
    public ArrayList<Subscriber<Account>> getSubscribers() {
        return this.subscribers;
    }
}
