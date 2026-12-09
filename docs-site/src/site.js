const role=document.querySelector('#role'), search=document.querySelector('#search');
function filter(){const q=search.value.toLowerCase(),r=role.value;document.querySelectorAll('#agents .card').forEach(card=>{card.hidden=(r!=='all'&&card.dataset.category!==r)||!card.textContent.toLowerCase().includes(q)})}
role.addEventListener('change',filter);search.addEventListener('input',filter);
document.querySelector('#theme').addEventListener('click',()=>document.body.classList.toggle('dark'));
document.querySelectorAll('.copy').forEach(b=>b.addEventListener('click',async()=>{await navigator.clipboard.writeText(b.dataset.copy);const old=b.textContent;b.textContent='Copied';setTimeout(()=>b.textContent=old,1200)}));
document.querySelectorAll('.stage').forEach(b=>b.addEventListener('click',()=>{const d=document.querySelector('#stage-detail');d.textContent=`/${b.dataset.stage}: ${b.dataset.stage==='feature'?'Orchestrator sequences requirements, design, build, review, test, and ship with explicit approval gates.':`Runs the ${b.dataset.stage} handoff with named inputs, artifacts, and unresolved decisions.`}`}));
