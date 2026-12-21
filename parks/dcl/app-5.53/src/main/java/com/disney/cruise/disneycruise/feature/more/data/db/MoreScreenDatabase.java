package com.disney.cruise.disneycruise.feature.more.data.db;

import androidx.room.RoomDatabase;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: MoreScreenDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/more/data/db/MoreScreenDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "moreScreenDao", "Lcom/disney/cruise/disneycruise/feature/more/data/db/MoreScreenDao;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class MoreScreenDatabase extends RoomDatabase {

    @JvmField
    public static final String DATABASE_NAME = "more.screen.db";

    public abstract MoreScreenDao moreScreenDao();
}
