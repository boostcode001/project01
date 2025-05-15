//[[Asyncronous Promise]]

//[기말고사 01(Promise)를 (async ~ await)로 작성]

// {1} Promise (비동기식으로 코딩)
// {2} async ~ await (비동기 처리를 동기처럼 코딩)

//Routing / Router(web) vs Router(network hardware)

//[7-5]Create (블로그 작성)

//[7-6]Update (블로그 수정)

//[7-4]Delete (블로그 삭제)
//W3C vs ECMA
//2009~~2014 --> CommonJS
//2015~       --> ESMoudle (React,Vue,NextJS,...)
// 변수 : var (X) ---> Hosting
//ECMA2015(ES6)
// 변수 : const, let
const deleteButton = document.getElementById('delete-btn');

if(deleteButton){
    deleteButton.addEventListener('click',event=>{
        let id = document.getElementById('article-id').value();
        fetch('/api/articles/{id}', {
            method:'Delete'
        })
            .then(()=>{
                alert('삭제가 완료되었습니다.');
                location.replace('/articles');
            })
        {

        }
    });
}