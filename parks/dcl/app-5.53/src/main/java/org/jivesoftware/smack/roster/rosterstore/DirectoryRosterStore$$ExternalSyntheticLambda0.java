package org.jivesoftware.smack.roster.rosterstore;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final /* synthetic */ class DirectoryRosterStore$$ExternalSyntheticLambda0 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return DirectoryRosterStore.rosterDirFilter(file);
    }
}
