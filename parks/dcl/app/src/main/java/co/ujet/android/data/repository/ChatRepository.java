package co.ujet.android.data.repository;

import android.content.SharedPreferences;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/data/repository/ChatRepository;", "Lco/ujet/android/data/repository/BaseRepository;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatRepository extends BaseRepository {
    public ChatRepository(SharedPreferences sharedPreferences) {
        super(sharedPreferences, "chat");
    }

    public final void a(int i) {
        a("chat_wait_time", i);
    }

    @Override // co.ujet.android.data.repository.BaseRepository
    public final void b(long j) {
        a(0L);
    }
}
