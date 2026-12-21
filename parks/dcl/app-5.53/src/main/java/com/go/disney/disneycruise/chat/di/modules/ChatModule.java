package com.go.disney.disneycruise.chat.di.modules;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import androidx.preference.PreferenceManager;
import androidx.work.WorkManager;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepository;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepositoryImpl;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepositoryImpl;
import com.go.disney.disneycruise.util.DbCipherUtils;
import com.go.disney.disneycruise.util.encrypt.EncryptedDatabase;
import com.go.disney.disneycruise.util.encrypt.EncryptedRoomDatabaseBuilder;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Named;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class ChatModule {
    private final Intent editNicknameIntent;
    private final Intent onBoardEntryPointIntent;

    @Provides
    DeskSelectionRepository provideDeskSelectionRepository(DeskSelectionRepositoryImpl deskSelectionRepositoryImpl) {
        return deskSelectionRepositoryImpl;
    }

    @Provides
    VirtualEntryChatRepository provideVirtualEntryChatRepository(VirtualEntryChatRepositoryImpl virtualEntryChatRepositoryImpl) {
        return virtualEntryChatRepositoryImpl;
    }

    @Provides
    WorkgroupQueueRepository provideWorkgroupQueueRepository(WorkgroupQueueRepositoryImpl workgroupQueueRepositoryImpl) {
        return workgroupQueueRepositoryImpl;
    }

    public ChatModule(Intent editNicknameIntent, Intent onBoardEntryPointIntent) {
        this.editNicknameIntent = editNicknameIntent;
        this.onBoardEntryPointIntent = onBoardEntryPointIntent;
    }

    @Provides
    @Named("EditNicknameIntent")
    public Intent provideEditNicknameIntent() {
        return this.editNicknameIntent;
    }

    @Provides
    @Named("OnBoardEntryPointIntent")
    public Intent provideOnBoardEntryPointIntent() {
        return this.onBoardEntryPointIntent;
    }

    @Provides
    ChatDatabase provideChatDatabase(Context context) {
        DbCipherUtils.INSTANCE.deleteDatabaseIfExists(context, "chat_rework_db.db");
        return (ChatDatabase) EncryptedRoomDatabaseBuilder.build(context, "new_chat_rework_db.db", (EncryptedDatabase) EncryptedDatabase.ChatDatabase.INSTANCE, ChatDatabase.class, false, "ChatDatabase");
    }

    @Provides
    Resources provideResources(Context context) {
        return context.getResources();
    }

    @Provides
    @Named("SMACK_CONFIG_VERSION_NAME")
    String provideVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "?";
        }
    }

    @Provides
    @Reusable
    @Named("SmackConfigValuesSharedPreferences")
    SharedPreferences provideSharedPreferences(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    @Provides
    @Reusable
    @Named("ChatMetricsAnalitycsLocalDataSharedPreferences")
    SharedPreferences provideChatMetricsAnalitycsLocalDataSharedPreferences(Context context) {
        return context.getSharedPreferences("chatNewRelicAnalitycsLocalData", 0);
    }

    @Provides
    @Reusable
    @Named("QueuePositionTimestampsSharedPreferences")
    SharedPreferences provideQueuePositionTimestampsSharedPreferences(Context context) {
        return context.getSharedPreferences("queuePositionTimestampsLocalStorage", 0);
    }

    @Provides
    @Named("FIXED_RECONNECTION_DELAY")
    Long provideLong(SmackConfigValues smackConfigValues) {
        return smackConfigValues.getFixedReconnectionDelay();
    }

    @Provides
    ExecutorService provideExecutorService() {
        return Executors.newCachedThreadPool();
    }

    @Provides
    WorkManager provideWorkManager(Application application) {
        return WorkManager.getInstance(application);
    }

    @Provides
    @Named(DCLProfileModule.IO_DISPATCHER)
    CoroutineDispatcher provideIoDispatcher() {
        return Dispatchers.getIO();
    }

    @Provides
    @Named("conversationId")
    SharedPreferences provideApiHeaderProviderPreferences(Application application) {
        return application.getSharedPreferences("conversationId", 0);
    }
}
