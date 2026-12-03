package R1;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

/* JADX INFO: compiled from: DBUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {
    public static void a(T1.b bVar) {
        ArrayList<String> arrayList = new ArrayList();
        Cursor cursorZ0 = bVar.z0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorZ0.moveToNext()) {
            try {
                arrayList.add(cursorZ0.getString(0));
            } catch (Throwable th) {
                cursorZ0.close();
                throw th;
            }
        }
        cursorZ0.close();
        for (String str : arrayList) {
            if (str.startsWith("room_fts_content_sync_")) {
                bVar.q("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static Cursor b(androidx.room.f fVar, T1.e eVar, boolean z4, CancellationSignal cancellationSignal) {
        Cursor cursorS = fVar.s(eVar, cancellationSignal);
        if (!z4 || !(cursorS instanceof AbstractWindowedCursor)) {
            return cursorS;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorS;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? b.a(abstractWindowedCursor) : cursorS;
    }

    public static int c(File file) throws Throwable {
        Throwable th;
        FileChannel fileChannel = null;
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                channel.tryLock(60L, 4L, true);
                channel.position(60L);
                if (channel.read(byteBufferAllocate) != 4) {
                    throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
                }
                byteBufferAllocate.rewind();
                int i5 = byteBufferAllocate.getInt();
                channel.close();
                return i5;
            } catch (Throwable th2) {
                th = th2;
                fileChannel = channel;
                if (fileChannel == null) {
                    throw th;
                }
                fileChannel.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
