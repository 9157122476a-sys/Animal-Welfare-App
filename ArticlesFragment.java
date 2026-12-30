import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.text.method.LinkMovementMethod;

public class ArticlesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_articles, container, false);
        TextView articlesTextView = view.findViewById(R.id.articlesTextView);

        articlesTextView.setText("1. [Animal Rights Article](https://www.example.com)\n\n" +
                "2. [Wildlife Protection Guide](https://www.example.com)\n\n");
        articlesTextView.setMovementMethod(LinkMovementMethod.getInstance());

        return view;
    }
}
