public class ArvoreMusica {
    private No raiz;

    public ArvoreMusica() {
        this.raiz = null;
    }

    public void inserir(Musica musica) {
        this.raiz = inserir(this.raiz, musica);
    }

    private No inserir(No atual, Musica musica) {
        if (atual == null) {
            return new No(musica);
        }
        if (musica.getId() < atual.musica.getId()) {
            atual.esquerda = inserir(atual.esquerda, musica);
        } else if (musica.getId() > atual.musica.getId()) {
            atual.direita = inserir(atual.direita, musica);
        }
        return atual;
    }

    public Musica buscar(int id) {
        return buscar(this.raiz, id);
    }

    private Musica buscar(No atual, int id) {
        if (atual == null || atual.musica.getId() == id) {
            if (atual != null) {
               return atual.musica;
               } else {
                  return null;
            }
        }
        if (id < atual.musica.getId()) {
            return buscar(atual.esquerda, id);
        }
        return buscar(atual.direita, id);
    }

    public void exibirEmOrdem() {
        exibirEmOrdem(this.raiz);
    }

    private void exibirEmOrdem(No atual) {
        if (atual != null) {
            exibirEmOrdem(atual.esquerda);
            System.out.println(atual.musica);
            exibirEmOrdem(atual.direita);
        }
    }
    public void remover(int id) {
    raiz = remover(raiz, id);
}

private No remover(No atual, int id) {

    if (atual == null) {
        return null;
    }

    if (id < atual.musica.getId()) {

        atual.esquerda =
            remover(atual.esquerda, id);

    } else if 
    (id > atual.musica.getId()) {

        atual.direita =
            remover(atual.direita, id);

    } else {

        if (atual.esquerda == null && atual.direita == null) {
            return null;
        }

        if (atual.esquerda == null) {
            return atual.direita;
        }

        if (atual.direita == null) {
            return atual.esquerda;
        }

        No menor = encontrarMenor(atual.direita);

        atual.musica = menor.musica;

        atual.direita =
            remover(atual.direita, menor.musica.getId());
    }

    return atual;
}

private No encontrarMenor(No atual) {

    while (atual.esquerda != null) {
        atual = atual.esquerda;
    }

    return atual;
}
}