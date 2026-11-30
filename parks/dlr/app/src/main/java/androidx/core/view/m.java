package androidx.core.view;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DragAndDropPermissions f7472a;

    static class a {
        static DragAndDropPermissions a(Activity activity, DragEvent dragEvent) {
            return activity.requestDragAndDropPermissions(dragEvent);
        }
    }

    private m(DragAndDropPermissions dragAndDropPermissions) {
        this.f7472a = dragAndDropPermissions;
    }

    public static m a(Activity activity, DragEvent dragEvent) {
        DragAndDropPermissions dragAndDropPermissionsA = a.a(activity, dragEvent);
        if (dragAndDropPermissionsA != null) {
            return new m(dragAndDropPermissionsA);
        }
        return null;
    }
}
