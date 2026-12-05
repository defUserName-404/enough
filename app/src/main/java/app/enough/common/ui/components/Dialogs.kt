package app.enough.common.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import app.enough.common.ui.S
import app.enough.common.ui.theme.Dims
import app.enough.common.ui.theme.EnoughType
import app.enough.common.ui.theme.LocalEnoughColors

/** Full-screen confirmation. Back, scrim and CANCEL all call [onDismiss]. */
@Composable
fun ConfirmDialog(
    title: String,
    detail: String,
    body: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    danger: Boolean = false,
    warning: String? = null,
) {
    val c = LocalEnoughColors.current
    BackHandler(onBack = onDismiss)
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Scrim(onDismiss)
        Column(
            Modifier.padding(Dims.Pad).fillMaxWidth().background(c.bg).border(2.dp, if (danger) c.red else c.fg)
                // Swallow taps so they don't fall through to the scrim.
                .pointerInput(Unit) { detectTapGestures {} }
                .padding(20.dp),
        ) {
            Txt(title, EnoughType.h2, if (danger) c.red else c.fg)
            Txt(detail, EnoughType.label, c.fg, Modifier.padding(top = 12.dp))
            Txt(body, EnoughType.body, c.fg, Modifier.padding(top = 10.dp))
            if (warning != null) Txt(warning, EnoughType.label, c.red, Modifier.padding(top = 10.dp))
            Row(Modifier.fillMaxWidth().padding(top = 20.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                EnoughButton(S.CANCEL, onDismiss, Modifier.weight(1f))
                EnoughButton(S.CONFIRM, onConfirm, Modifier.weight(1f), if (danger) BtnStyle.DANGER else BtnStyle.PRIMARY)
            }
        }
    }
}
