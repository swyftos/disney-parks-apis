package com.go.disney.disneycruise.athome.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template44;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.explore.data.ExploreRemoteSource;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeExploreRemoteSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/athome/remote/AtHomeExploreRemoteSource;", "Lcom/go/disney/disneycruise/explore/data/ExploreRemoteSource;", "atHomeApiClient", "Lcom/go/disney/disneycruise/athome/remote/AtHomeApiClient;", "<init>", "(Lcom/go/disney/disneycruise/athome/remote/AtHomeApiClient;)V", "getExploreHome", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template44;", "shipName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeExploreRemoteSource implements ExploreRemoteSource {
    public static final String AT_HOME_EXPLORE_REMOTE_SOURCE_KEY = "AtHomeExploreRemoteSource";
    private final AtHomeApiClient atHomeApiClient;
    public static final int $stable = 8;

    public AtHomeExploreRemoteSource(AtHomeApiClient atHomeApiClient) {
        Intrinsics.checkNotNullParameter(atHomeApiClient, "atHomeApiClient");
        this.atHomeApiClient = atHomeApiClient;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #0 {Exception -> 0x0032, blocks: (B:4:0x000c, B:6:0x001c, B:11:0x0024, B:12:0x002c), top: B:19:0x000c }] */
    @Override // com.go.disney.disneycruise.explore.data.ExploreRemoteSource
    public Object getExploreHome(String str, Continuation<? super Resource<Template44>> continuation) throws JsonParseException {
        Object error;
        Resource<JsonElement> exploreHome = this.atHomeApiClient.getExploreHome(str);
        if (exploreHome instanceof Resource.Success) {
            try {
                Template templateFromJson = GenericSectionsMapper.getTemplateFromJson(String.valueOf(((Resource.Success) exploreHome).getData()));
                if (templateFromJson != null) {
                    if (!(templateFromJson instanceof Template44)) {
                        templateFromJson = null;
                    }
                    if (templateFromJson != null) {
                        error = new Resource.Success((Template44) templateFromJson);
                    } else {
                        error = new Resource.Error(null, 1, null);
                    }
                } else {
                    error = new Resource.Error(null, 1, null);
                }
                return error;
            } catch (Exception unused) {
                return new Resource.Error(null, 1, null);
            }
        }
        return new Resource.Error(null, 1, null);
    }
}
