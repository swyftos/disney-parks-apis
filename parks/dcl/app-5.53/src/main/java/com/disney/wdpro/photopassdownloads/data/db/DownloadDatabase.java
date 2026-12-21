package com.disney.wdpro.photopassdownloads.data.db;

import androidx.room.RoomDatabase;
import kotlin.Metadata;

/* JADX INFO: compiled from: DownloadDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/data/db/DownloadDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "downloadDao", "Lcom/disney/wdpro/photopassdownloads/data/db/DownloadDao;", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DownloadDatabase extends RoomDatabase {
    public abstract DownloadDao downloadDao();
}
