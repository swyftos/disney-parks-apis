package io.cucumber.datatable.dependency.difflib.myers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class DiffNode extends PathNode {
    @Override // io.cucumber.datatable.dependency.difflib.myers.PathNode
    public boolean isSnake() {
        return false;
    }

    public DiffNode(int i, int i2, PathNode pathNode) {
        super(i, i2, pathNode == null ? null : pathNode.previousSnake());
    }
}
