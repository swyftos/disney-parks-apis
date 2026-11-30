package com.disney.wdpro.dinecheckin.service.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J.\u0010\u0013\u001a\u00020\u00142\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0016j\b\u0012\u0004\u0012\u00020\u000f`\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManagerImpl;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "gson", "Lcom/google/gson/Gson;", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "editor", "Landroid/content/SharedPreferences$Editor;", "readList", "", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "userSwid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeList", "", CheckInServiceConstantsKt.PATH_RESERVATIONS, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteData", "getPreferencesKey", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class DineWalkUpListDataStorageManagerImpl implements DineWalkUpListDataStorageManager {

    @NotNull
    public static final String DINE_WALK_UP_LIST_FILE = "walk_up_list";

    @NotNull
    public static final String DINE_WALK_UP_LIST_PREFERENCES_FILE = "dine_walk_up_shared_pref";
    private final SharedPreferences.Editor editor;

    @NotNull
    private final Gson gson;
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public DineWalkUpListDataStorageManagerImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.gson = new Gson();
        SharedPreferences sharedPreferences = context.getSharedPreferences(DINE_WALK_UP_LIST_PREFERENCES_FILE, 0);
        this.sharedPreferences = sharedPreferences;
        this.editor = sharedPreferences.edit();
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager
    @Nullable
    public Object deleteData(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        this.editor.remove(getPreferencesKey(str)).commit();
        return Unit.INSTANCE;
    }

    @NotNull
    public final String getPreferencesKey(@NotNull String userSwid) {
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        return "walk_up_list " + userSwid;
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager
    @Nullable
    public Object readList(@NotNull String str, @NotNull Continuation<? super List<Reservation>> continuation) {
        if (!this.sharedPreferences.contains(getPreferencesKey(str))) {
            return null;
        }
        String string = this.sharedPreferences.getString(getPreferencesKey(str), "");
        Type type = new TypeToken<List<? extends Reservation>>() { // from class: com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManagerImpl$readList$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Gson gson = this.gson;
        return (List) (gson == null ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type));
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager
    @Nullable
    public Object writeList(@NotNull ArrayList<Reservation> arrayList, @NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Gson gson = this.gson;
        String json = gson == null ? gson.toJson(arrayList) : GsonInstrumentation.toJson(gson, arrayList);
        SharedPreferences.Editor editor = this.editor;
        editor.putString(getPreferencesKey(str), json);
        editor.commit();
        return Unit.INSTANCE;
    }
}
